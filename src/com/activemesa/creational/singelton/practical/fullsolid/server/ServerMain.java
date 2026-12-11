package com.activemesa.creational.singelton.practical.fullsolid.server;

import com.activemesa.creational.singelton.practical.fullsolid.singelton.SingletonLogger;
import com.activemesa.creational.singelton.practical.fullsolid.impl.FileLogger;

import java.io.IOException;

/// # ***Singleton pattern, demonstrated through Logger application, with full SOLID principles applied.***
public class ServerMain {

    static void main(String[] args) {
        int port = 12345;
        String pathToLogFile = "D:/Udemy9/Java-Master-SOLID-Principles-and-Top-Design-Patterns/Logs/server_log.log";

        try {
            // Wrap the FileLogger with the SingletonLogger
            FileLogger fileLogger = new FileLogger(pathToLogFile);
            SingletonLogger singletonLogger = SingletonLogger.getInstance(fileLogger);

            // Create and start the logging server with the singletonLogger
            LoggingServer server = new LoggingServer(port, singletonLogger);
            System.out.println("Logging Server started on port " + port + ". Listening for log messages...");

            // This method should block, listening for incoming connections
            server.startServer();

            // After the server is stopped (e.g., via a shutdown command), clean up resources
            System.out.println("Logging Server has been stopped.");
        } catch (IOException e) {
            System.err.println("An error occurred while starting the logging server: " + e.getMessage());
            e.printStackTrace();
        }

    }
}
