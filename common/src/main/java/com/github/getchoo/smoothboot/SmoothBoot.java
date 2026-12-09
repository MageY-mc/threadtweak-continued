package com.github.getchoo.smoothboot;

import com.github.getchoo.smoothboot.config.ConfigHandler;
import com.github.getchoo.smoothboot.config.SmoothBootConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public final class SmoothBoot {
    public static final String MOD_ID = "threadtweak";
    public static final String NAME = "ThreadTweak";

    public static final Logger LOGGER = LoggerFactory.getLogger(NAME);

    public static volatile SmoothBootConfig config;

    public static volatile boolean initConfig = false;
    public static volatile boolean initMainWorker = false;
    public static volatile boolean initIOWorker = false;

    private SmoothBoot() {}

    public static synchronized void ensureConfig() {
        if (!initConfig) {
            regConfig();
            initConfig = true;
        }
    }

    public static void regConfig() {
        try {
            config = ConfigHandler.readConfig();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to initialize " + NAME + " config", e);
        }
        LOGGER.info("{} config initialized", NAME);
    }

    public static int getMaxBackgroundThreads() {
        String value = System.getProperty("max.bg.threads");
        if (value != null) {
            try {
                int parsed = Integer.parseInt(value);
                if (parsed >= 1 && parsed <= 255) {
                    return parsed;
                }
            } catch (NumberFormatException ignored) {
            }
        }
        return 255;
    }
}
