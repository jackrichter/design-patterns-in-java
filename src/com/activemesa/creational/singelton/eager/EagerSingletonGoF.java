package com.activemesa.creational.singelton.eager;

/// # ***Eager GoF Singleton Implementation***
/// ***Observe: This solution is threadsafe by itself!***
public class EagerSingletonGoF {
    private static final EagerSingletonGoF instance = new EagerSingletonGoF();

    private EagerSingletonGoF() {}

    public static EagerSingletonGoF getInstance() {
        return instance;
    }

    static void main(String[] args) {
        EagerSingletonGoF firstInstance = EagerSingletonGoF.getInstance();
        EagerSingletonGoF secondInstance = EagerSingletonGoF.getInstance();
        System.out.println("First eager GoF instance hash: " + firstInstance.hashCode());
        System.out.println("Second eager GoF instance hash: " + secondInstance.hashCode());
    }
}
