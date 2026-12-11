package com.activemesa.creational.singelton.serialize;

import java.io.Serializable;

/// # ***GoF Serializable Singleton With Protection***
public class Singleton implements Serializable {
    private static final long serialVersionUID = 1L;
    private static Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    /// ***This is called just before the actual instance is returned.***\
    /// ***In case of Singleton, here we can force return of the already existing***\
    /// ***singleton instance reference instead of deserialized instance reference***
    protected Object readResolve() {
        return instance;
    }
}
