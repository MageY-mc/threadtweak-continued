package com.github.getchoo.smoothboot.config;

import com.github.getchoo.smoothboot.SmoothBoot;

public class SmoothBootConfig {
    public ThreadCount threadCount = new ThreadCount();
    public ThreadPriority threadPriority = new ThreadPriority();

    public static class ThreadCount {
        public int bootstrap = 1;
        public int main = Math.clamp(
            (long) (Runtime.getRuntime().availableProcessors() - 1),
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

        threadPriority.game = Math.clamp((long) threadPriority.game, Thread.MIN_PRIORITY, Thread.MAX_PRIORITY);
        threadPriority.integratedServer = Math.clamp((long) threadPriority.integratedServer, Thread.MIN_PRIORITY, Thread.MAX_PRIORITY);
        threadPriority.bootstrap = Math.clamp((long) threadPriority.bootstrap, Thread.MIN_PRIORITY, Thread.MAX_PRIORITY);
        threadPriority.main = Math.clamp((long) threadPriority.main, Thread.MIN_PRIORITY, Thread.MAX_PRIORITY);
        threadPriority.io = Math.clamp((long) threadPriority.io, Thread.MIN_PRIORITY, Thread.MAX_PRIORITY);
    }
}
