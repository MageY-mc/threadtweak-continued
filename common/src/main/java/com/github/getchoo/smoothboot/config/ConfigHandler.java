package com.github.getchoo.smoothboot.config;

import com.github.getchoo.smoothboot.SmoothBoot;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ConfigHandler {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private ConfigHandler() {}

    public static Path getConfigPath() {
        return Path.of(System.getProperty("user.dir"), "config", SmoothBoot.MOD_ID + ".json");
    }

    public static SmoothBootConfig readConfig() throws IOException {
        Path configPath = getConfigPath();
        SmoothBoot.LOGGER.debug("Config path: {}", configPath);

        SmoothBootConfig config;
        try (Reader reader = Files.newBufferedReader(configPath, StandardCharsets.UTF_8)) {
            config = GSON.fromJson(reader, SmoothBootConfig.class);
            if (config == null) {
                throw new NullPointerException("Empty config file");
            }
            config.validate();
            writeConfig(configPath, config);
            SmoothBoot.LOGGER.debug("Loaded config: {}", config);
        } catch (NullPointerException | JsonParseException | IOException e) {
            config = new SmoothBootConfig();
            config.validate();
            Path parent = configPath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            writeConfig(configPath, config);
            SmoothBoot.LOGGER.debug("New config file created at {}", configPath);
        }
        return config;
    }

    private static void writeConfig(Path configPath, SmoothBootConfig config) throws IOException {
        try (Writer writer = Files.newBufferedWriter(configPath, StandardCharsets.UTF_8)) {
            GSON.toJson(config, writer);
        }
    }
}
