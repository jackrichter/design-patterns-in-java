package com.activemesa.creational.singelton.generic;

/// # ***Singleton Gof Simple, Lazy, implementation***
///  ***Note that this is a *lazy* instantiation version of the singleton***
public class SingletonGoFGeneric {
    private static SingletonGoFGeneric instance;        // Single instance

    private SingletonGoFGeneric() {
        //private constructor to prevent casual instantiation
    }

    /// ***Note that this is created *on demand* which means that this is a***\
    /// ***lazy instantiation implementation which will not create an instance***\
    /// ***until the first client request***
    public static SingletonGoFGeneric getInstance() {
        if (instance == null) {
            instance = new SingletonGoFGeneric();
        }
        return instance;
    }

    static void main(String[] args) {

        SingletonGoFGeneric firstInstance = SingletonGoFGeneric.getInstance();
        SingletonGoFGeneric secondInstance = SingletonGoFGeneric.getInstance();
        System.out.println("First GoF instance hash: " + firstInstance.hashCode());
        System.out.println("Second GoF instance hash: " + secondInstance.hashCode());
    }
}
