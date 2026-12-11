package com.activemesa.creational.singelton.practical.fullsolid.impl;

import com.activemesa.creational.singelton.practical.fullsolid.core.Logger;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.Socket;

public class NetworkLogger implements Logger {

    // hostname and port: The network address and port of the logging server.
    private String hostname;
    private int port;

    public NetworkLogger(String hostname, int port) {
        this.hostname = hostname;
        this.port = port;
    }

    @Override
    public void log(String message) {
        try (Socket socket = new Socket(hostname, port)) {
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            writer.write(message);
            writer.newLine();
            writer.flush();
        } catch (IOException e) {
            System.err.println("Failed to send log message: " + e.getMessage());
        }
    }
}
