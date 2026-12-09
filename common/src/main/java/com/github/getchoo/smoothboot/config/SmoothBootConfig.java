package com.github.getchoo.smoothboot.config;

import com.github.getchoo.smoothboot.SmoothBoot;
import net.minecraft.util.Mth;

public class SmoothBootConfig {
    public ThreadCount threadCount = new ThreadCount();
    public ThreadPriority threadPriority = new ThreadPriority();

    public static class ThreadCount {
        public int bootstrap = 1;
        public int main = Mth.clamp(
            Runtime.getRuntime().availableProcessors() - 1,
            1,
            SmoothBoot.getMaxBackgroundThreads()
        );
    }

    public static class ThreadPriority {
        public int game = 5;
        public int bootstrap = 1;
        public int main = 1;
        public int io = 1;
        public int integratedServer = 5;
    }

    public void validate() {
        if (threadCount == null) {
            threadCount = new ThreadCount();
        }
        if (threadPriority == null) {
            threadPriority = new ThreadPriority();
        }

        threadCount.bootstrap = Math.max(threadCount.bootstrap, 1);
        threadCount.main = Math.max(threadCount.main, 1);

        threadPriority.game = Mth.clamp(threadPriority.game, Thread.MIN_PRIORITY, Thread.MAX_PRIORITY);
        threadPriority.integratedServer = Mth.clamp(threadPriority.integratedServer, Thread.MIN_PRIORITY, Thread.MAX_PRIORITY);
        threadPriority.bootstrap = Mth.clamp(threadPriority.bootstrap, Thread.MIN_PRIORITY, Thread.MAX_PRIORITY);
        threadPriority.main = Mth.clamp(threadPriority.main, Thread.MIN_PRIORITY, Thread.MAX_PRIORITY);
        threadPriority.io = Mth.clamp(threadPriority.io, Thread.MIN_PRIORITY, Thread.MAX_PRIORITY);
    }
}
