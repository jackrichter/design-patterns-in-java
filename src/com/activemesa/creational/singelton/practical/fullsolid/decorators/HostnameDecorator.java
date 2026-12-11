package com.activemesa.creational.singelton.practical.fullsolid.decorators;

import com.activemesa.creational.singelton.practical.fullsolid.core.Logger;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class HostnameDecorator extends AbstractLogDecorator {

    public HostnameDecorator(Logger logger) {
        super(logger);
    }

    @Override
    protected String decorate(String message) {
        String hostname;
        try {
            hostname = InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            hostname = "Unknown Host";
        }
        return String.format("[%s] %s", hostname, message);
    }
}
