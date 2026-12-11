package com.activemesa.creational.singelton.practical.fullsolid.demo;

import com.activemesa.creational.singelton.practical.fullsolid.core.Logger;
import com.activemesa.creational.singelton.practical.fullsolid.decorators.HostnameDecorator;
import com.activemesa.creational.singelton.practical.fullsolid.decorators.TimestampDecorator;
import com.activemesa.creational.singelton.practical.fullsolid.impl.NetworkLogger;
import com.activemesa.creational.singelton.practical.fullsolid.singelton.SingletonLogger;

public class NetworkLoggerDemo {

    static void main(String[] args) {
        String hostname = "localhost";
        int port = 12345;

        // Initialize the NetworkLogger
        NetworkLogger networkLogger = new NetworkLogger(hostname, port);

        // NetworkLogger wrapped in a decorated SingletonLogger
        SingletonLogger singletonLogger = SingletonLogger.getInstance(networkLogger);
        Logger decoratedNetworkLogger = new TimestampDecorator(new HostnameDecorator(singletonLogger));

        // Send 5 log messages
        int messageCount = 5;
        for (int i = 1; i <= messageCount; i++) {
            // Construct the message with sequential numbering
            String message = String.format("Message %03d from NetworkLogger", i);
            decoratedNetworkLogger.log(message);

            // Wait for 0.5 seconds before sending the next message
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.err.println("Interrupted while waiting for next message");
                Thread.currentThread().interrupt();     // Set the interrupt flag
                break;       // Exit the loop if the thread is interrupted
            }
        }

    }
}
