package com.activemesa.creational.singelton.dcl;

/// # ***DCL Singleton - Double Check Lock***
public class SingletonDCL {
    // Needs to be volatile!
    private static volatile SingletonDCL instance;

    private SingletonDCL() {}

    public static SingletonDCL getInstance() {
        if (instance == null) {             // first check
            synchronized (SingletonDCL.class) {     // Synchronization only the first time
                if (instance == null) {     // second check
                    instance = new SingletonDCL();
                }
            }
        }
        return instance;
    }

    static void main(String[] args) {
        SingletonDCL firstInstance = SingletonDCL.getInstance();
        SingletonDCL secondInstance = SingletonDCL.getInstance();
        System.out.println("First SingletonDCL instance hash: " + firstInstance.hashCode());
        System.out.println("Second SingletonDCL instance hash: " + secondInstance.hashCode());
    }
}
