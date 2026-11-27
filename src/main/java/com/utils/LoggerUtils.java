package com.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtils {

    private static Logger getLogger() {
        String callingClassName = Thread.currentThread().getStackTrace()[3].getClassName();
        return LogManager.getLogger(callingClassName);
    }

    public static void info(String message) {
        getLogger().info(message);
    }

    public static void warn(String message) {
        getLogger().warn(message);
    }

    public static void error(String message) {
        getLogger().error(message);
    }

    public static void error(String message, Throwable throwable) {
        getLogger().error(message, throwable);
    }

    public static void debug(String message) {
        getLogger().debug(message);
    }
}