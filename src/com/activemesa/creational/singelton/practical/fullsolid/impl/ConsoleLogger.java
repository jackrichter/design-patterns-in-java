package com.activemesa.creational.singelton.practical.fullsolid.impl;

import com.activemesa.creational.singelton.practical.fullsolid.core.Logger;

public class ConsoleLogger implements Logger {

    @Override
    public void log(String message) {
        System.out.println(message);
    }
}
