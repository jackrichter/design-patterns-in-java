package com.activemesa.creational.singelton.practical.fullsolid.decorators;

import com.activemesa.creational.singelton.practical.fullsolid.core.Logger;

public abstract class AbstractLogDecorator implements Logger {
    protected Logger wrapedLogger;

    public AbstractLogDecorator(Logger logger) {
        this.wrapedLogger = logger;
    }

    @Override
    public void log(String message) {
        wrapedLogger.log(decorate(message));
    }

    /// ***Abstract method that subclasses will implement to provide specific decoration***
    protected abstract String decorate(String message);
}
