package com.activemesa.creational.singelton.practical.fullsolid.server;

import com.activemesa.creational.singelton.practical.fullsolid.core.Logger;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class LoggingServer {

    private final int port;
    private final Logger logger;
    private boolean isRunning;

    public LoggingServer(int port, Logger logger) {
        this.port = port;
        this.logger = logger;
        this.isRunning = true;
    }

    public void startServer() {
        try (ServerSocket serverSocket = new ServerSocket(this.port)) {
            System.out.println("Logging server is running on port: " + this.port);

            while (this.isRunning) {
                try (Socket clientSocket = serverSocket.accept();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {
                    String messageLine;
                    while ((messageLine = reader.readLine()) != null) {
                        this.logger.log(messageLine);
                        System.out.println(messageLine);
                    }
                } catch(Exception e) {      // Any exception related to the client connection
                    System.err.println("An error occurred in a client connection: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Logging server failed to start: " + e.getMessage());
        }
    }

    public void stopServer() {
        this.isRunning = false;
        System.out.println("Logging server is stopping...");
    }
}
