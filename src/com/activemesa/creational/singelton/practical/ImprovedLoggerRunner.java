package com.activemesa.creational.singelton.practical;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.time.LocalDateTime;

/// # ***An Improved implementation of the Singleton pattern with Abstraction introduced***
public class ImprovedLoggerRunner {

    static void main(String[] args) {
        // Using the SingletonLogger
        SingletonFileLogger logger = SingletonFileLogger.getInstance("D:/Udemy9/Java-Master-SOLID-Principles-and-Top-Design-Patterns/Logs/app.log");
        logger.log("Improved Singleton logger message with decoration.");

        // Reusing the same instance
        SingletonFileLogger anotherLoggerInstance = SingletonFileLogger.getInstance("ignoredFileName.log");
        anotherLoggerInstance.log("Another message, same imrpoved singleton logger instance.");
    }
}

abstract class AbstractLogger {
    protected PrintWriter writer;

    // Method to log a message. This is final to ensure the logging process consistency,
    // but it delegates to `decorate`, which subclasses can customize.
    public final void log(String message) {
        String decoratedMessage = decorate(message);
        writer.println(decoratedMessage);
        writer.flush();
    }

    // Method to decorate a message. Subclasses should override this to provide custom decoration.
    protected String decorate(String message) {
        try {
            String computerName = InetAddress.getLocalHost().getHostName();
            LocalDateTime now = LocalDateTime.now();
            return String.format("[%s] [%s] %s", computerName, now, message);
        } catch (IOException e) {
            LocalDateTime now = LocalDateTime.now();
            return String.format("[Unknown Host] [%s] %s", now, message);
        }
    }

}

class SingletonFileLogger extends AbstractLogger {
    private static SingletonFileLogger instance;

    // Private constructor to prevent external instantiation
    private SingletonFileLogger(String fileName) throws IOException {
        writer = new PrintWriter(new FileWriter(fileName, true));
    }
    // Public method to get the singleton instance lazily. It synchronizes on the class object
    // to ensure thread safety during instance creation.
    public static synchronized SingletonFileLogger getInstance(String fileName) {
        if (instance == null) {
            try {
                instance = new SingletonFileLogger(fileName);
            } catch (IOException e) {
                throw new RuntimeException("Failed to initialize logger", e);
            }
        }
        return instance;
    }
}
