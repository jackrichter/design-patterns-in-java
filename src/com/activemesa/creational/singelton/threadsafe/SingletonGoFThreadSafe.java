package com.activemesa.creational.singelton.threadsafe;

/// # ***Threadsafe, Lazy, GoF Singleton Implementation***
public class SingletonGoFThreadSafe {
    private static SingletonGoFThreadSafe instance = null;

    private SingletonGoFThreadSafe() {}

    /// ***Synchronization makes it thread-safe***
    public static synchronized SingletonGoFThreadSafe getInstance() {
        if (instance == null) {
            instance = new SingletonGoFThreadSafe();
        }
        return instance;
    }

    static void main(String[] args) {
        SingletonGoFThreadSafe firstInstance = SingletonGoFThreadSafe.getInstance();
        SingletonGoFThreadSafe secondInstance = SingletonGoFThreadSafe.getInstance();
        System.out.println("First Thread-Safe instance hash: " + firstInstance.hashCode());
        System.out.println("Second Thread-Safe instance hash: " + secondInstance.hashCode());
    }
}
