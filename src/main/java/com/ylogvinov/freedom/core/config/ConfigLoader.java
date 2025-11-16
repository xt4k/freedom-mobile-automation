package com.ylogvinov.freedom.core.config;

import com.ylogvinov.freedom.core.util.PropertiesUtils;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.aeonbits.owner.ConfigFactory;

import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

import static java.lang.System.getProperty;

@Slf4j
public class ConfigLoader {
    private static final String DEFAULT_ENV = "qa";
    public static final String ENV = "environment";

    @Getter
    private final String environment;
    private final ConcurrentHashMap<String, String> configMap = new ConcurrentHashMap<>();
    private final ProjectConfig configProperties;

    private ConfigLoader() {
        PropertiesUtils.loadIntoMap("config/common.properties", configMap);
        PropertiesUtils.loadIntoMap("config/user.properties", configMap);
        this.environment = getProperty(ENV, configMap.getOrDefault(ENV, DEFAULT_ENV));
        log.info("Environment set to '{}'", environment);
        PropertiesUtils.loadIntoMap("config/%s.properties".formatted(environment.toLowerCase()), configMap);
        PropertiesUtils.loadIntoMap("testrail.properties", configMap);
        PropertiesUtils.loadIntoMap("allure.properties", configMap);
        PropertiesUtils.loadSystemProperties(configMap);
        this.configProperties = initConfigProperties();
    }

    public static ConfigLoader getInstance() {
        return Holder.INSTANCE;
    }

    public ProjectConfig getConfig() {
        return configProperties;
    }

    private ProjectConfig initConfigProperties() {
        Properties properties = new Properties();
        properties.putAll(configMap);
        return ConfigFactory.create(ProjectConfig.class, properties);
    }

    private static class Holder {
        private static final ConfigLoader INSTANCE = new ConfigLoader();
    }
}