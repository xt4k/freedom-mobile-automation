package com.ylogvinov.freedom.core.util;

import com.ylogvinov.freedom.core.exception.UtilsException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class PropertiesUtils {

    public static Properties loadFromClasspath(String path) {
        try (InputStream input = PropertiesUtils.class.getClassLoader().getResourceAsStream(path)) {
            if (input == null) {
                log.warn("Properties file '{}' not found in classpath.", path);
                return new Properties();
            }
            Properties props = new Properties();
            props.load(input);
            log.info("Loaded properties from '{}'", path);
            return props;
        } catch (IOException e) {
            throw new UtilsException("Failed to load properties from '%s': %s".formatted(path, e.getMessage()));
        }
    }

    public static void loadIntoMap(String path, Map<String, String> targetMap) {
        Properties props = loadFromClasspath(path);
        props.forEach((k, v) -> targetMap.put(k.toString(), v.toString()));
    }

    public static void loadSystemProperties(Map<String, String> targetMap) {
        System.getProperties()
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() != null)
                .forEach(entry -> targetMap.put(entry.getKey().toString(), entry.getValue().toString()));
        log.info("Loaded system properties into config map.");
    }
}