package com.activemesa.creational.singelton.practical;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.time.LocalDateTime;

/// # ***Logging example using a common implementation and a Singleton pattern implementation***
/// ***This is the basic implementation before all the SOLID principles are applied.***\
/// ***It is not reusable, extendable or flexible enough.***
public class BasicLoggerRunner {

    static void main() {
        // Without Singleton first
        try {
            BasicLogger logger = new BasicLogger("D:/Udemy9/Java-Master-SOLID-Principles-and-Top-Design-Patterns/Logs/app.log");

            // Log a few messages
            logger.log("Starting the application. 2");
            logger.log("Performing some operations... 2");
            logger.log("An example warning message. 2");
            logger.log("Shutting down the application. 2");

            System.out.println("Logging completed. Check the app.log file.");
        } catch (IOException e) {
            System.err.println("An error occurred while initializing the logger: " + e.getMessage());
            e.printStackTrace();
        }

        // With Singleton
        SingletonLogger singletonLogger = SingletonLogger.getInstance("D:/Udemy9/Java-Master-SOLID-Principles-and-Top-Design-Patterns/Logs/app.log");
        singletonLogger.log("This is a singleton logger message.");

        // Another call to the SingletonLogger. No need to specify the file name!!
        SingletonLogger anotherInstance = SingletonLogger.getInstance("ignoredFileName");
        anotherInstance.log("Another message via singleton logger.");
    }
}

/// ***No Singleton***
class BasicLogger {
    private PrintWriter writer;

    public BasicLogger(String fileName) throws IOException {
        writer = new PrintWriter(new FileWriter(fileName, true));
    }

    public void log(String message) {
        String decoratedMessage = decorate(message);
        writer.println(decoratedMessage);
        writer.flush();     // Flush the buffer to ensure the message is written immediately
    }

    private String decorate(String message) {
        try {
            String computerName = InetAddress.getLocalHost().getHostName();
            LocalDateTime now = LocalDateTime.now();
            return String.format("[%s] [%s] %s", computerName, now, message);
        } catch (IOException e) {
            LocalDateTime now = LocalDateTime.now();
            return String.format("[Unknown host] [%s] %s", now, message);
        }
    }
}

/// ***Singleton***
class SingletonLogger {
    private static SingletonLogger instance;
    private PrintWriter writer;

    private SingletonLogger(String fileName) throws IOException {
        writer = new PrintWriter(new FileWriter(fileName, true));
    }

    public static synchronized SingletonLogger getInstance(String fileName) {
        if (instance == null) {
            try {
                instance = new SingletonLogger(fileName);
            } catch (IOException e) {
                throw new RuntimeException("Failed to initialize logger", e);
            }
        }
        return instance;
    }

    public void log(String message) {
        String decoratedMessage = decorate(message);
        writer.println(decoratedMessage);
        writer.flush();     // Flush the buffer to ensure the message is written immediately
    }

    private String decorate(String message) {
        try {
            String computerName = InetAddress.getLocalHost().getHostName();
            LocalDateTime now = LocalDateTime.now();
            return String.format("[%s] [%s] %s", computerName, now, message);
        } catch (IOException e) {
            LocalDateTime now = LocalDateTime.now();
            return String.format("[Unknown host] [%s] %s", now, message);
        }
    }
}
