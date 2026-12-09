package com.github.getchoo.smoothboot.mixin;

import com.github.getchoo.smoothboot.SmoothBoot;
import com.github.getchoo.smoothboot.util.LoggingForkJoinWorkerThread;
import com.mojang.jtracy.TracyClient;
import net.minecraft.TracingExecutor;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinWorkerThread;
import java.util.concurrent.atomic.AtomicInteger;

@Mixin(Util.class)
public abstract class UtilMixin {

    @Shadow @Final @Mutable
    private static TracingExecutor BACKGROUND_EXECUTOR;

    @Shadow @Final @Mutable
    private static TracingExecutor IO_POOL;

    @Shadow
    private static void onThreadException(Thread thread, Throwable throwable) {}

    @Inject(method = "backgroundExecutor", at = @At("HEAD"))
    private static void onGetBackgroundExecutor(CallbackInfoReturnable<TracingExecutor> cir) {
        if (!SmoothBoot.initMainWorker) {
            BACKGROUND_EXECUTOR = tt$replaceWorker("Main");
            SmoothBoot.LOGGER.debug("Main worker replaced");
            SmoothBoot.initMainWorker = true;
        }
    }

    @Inject(method = "ioPool", at = @At("HEAD"))
    private static void onGetIoPool(CallbackInfoReturnable<TracingExecutor> cir) {
        if (!SmoothBoot.initIOWorker) {
            IO_POOL = tt$replaceIoWorker();
            SmoothBoot.LOGGER.debug("IO worker replaced");
            SmoothBoot.initIOWorker = true;
        }
    }

    @Unique
    private static TracingExecutor tt$replaceWorker(String name) {
        SmoothBoot.ensureConfig();

        AtomicInteger workerCount = new AtomicInteger(1);
        int threads = Mth.clamp(
            tt$select(name, SmoothBoot.config.threadCount.bootstrap, SmoothBoot.config.threadCount.main),
            1,
            0x7fff
        );
        int priority = tt$select(name, SmoothBoot.config.threadPriority.bootstrap, SmoothBoot.config.threadPriority.main);

        ExecutorService service = new ForkJoinPool(threads, forkJoinPool -> {
            String workerName = "Worker-" + name + "-" + workerCount.getAndIncrement();
            SmoothBoot.LOGGER.debug("Initialized {}", workerName);

            ForkJoinWorkerThread thread = new LoggingForkJoinWorkerThread(
                forkJoinPool,
                SmoothBoot.LOGGER,
                workerName,
                name.hashCode()
            );
            thread.setPriority(priority);
            thread.setName(workerName);
            return thread;
        }, UtilMixin::onThreadException, true);

        return new TracingExecutor(service);
    }

    @Unique
    private static TracingExecutor tt$replaceIoWorker() {
        SmoothBoot.ensureConfig();

        AtomicInteger workerCount = new AtomicInteger(1);
        int priority = SmoothBoot.config.threadPriority.io;
        String prefix = "IO-Worker-";

        ExecutorService service = Executors.newCachedThreadPool(runnable -> {
            String workerName = prefix + workerCount.getAndIncrement();
            SmoothBoot.LOGGER.debug("Initialized {}", workerName);

            Thread thread = new Thread(runnable, workerName);
            TracyClient.setThreadName(workerName, prefix.hashCode());
            thread.setDaemon(false);
            thread.setPriority(priority);
            thread.setUncaughtExceptionHandler(UtilMixin::onThreadException);
            return thread;
        });

        return new TracingExecutor(service);
    }

    @Unique
    private static <T> T tt$select(String name, T bootstrap, T main) {
        return Objects.equals(name, "Bootstrap") ? bootstrap : main;
    }
}
