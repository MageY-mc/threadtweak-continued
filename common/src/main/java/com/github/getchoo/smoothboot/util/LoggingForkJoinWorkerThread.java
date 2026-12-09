package com.github.getchoo.smoothboot.util;

import com.mojang.jtracy.TracyClient;
import org.slf4j.Logger;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinWorkerThread;

public class LoggingForkJoinWorkerThread extends ForkJoinWorkerThread {
    private final Logger logger;
    private final String threadName;
    private final int tracyColor;

    public LoggingForkJoinWorkerThread(ForkJoinPool pool, Logger logger, String threadName, int tracyColor) {
        super(pool);
        this.logger = logger;
        this.threadName = threadName;
        this.tracyColor = tracyColor;
    }

    @Override
    protected void onStart() {
        TracyClient.setThreadName(this.threadName, this.tracyColor);
        super.onStart();
    }

    @Override
    protected void onTermination(Throwable throwable) {
        if (throwable != null) {
            logger.warn("{} died", this.getName(), throwable);
        } else {
            logger.debug("{} shutdown", this.getName());
        }
        super.onTermination(throwable);
    }
}
