package com.activemesa.creational.singelton.billpugh;

/// # ***Singleton Bill Pugh***
public class SingletonBillPugh {

    private SingletonBillPugh() {}

    /// ***Static inner class. When the SingletonBillPugh class is loaded,***\
    /// ***the SingletonHelper class is not. Thus, thread safety is guaranteed.***
    private static class SingletonHelper {
        private static final SingletonBillPugh INSTANCE = new SingletonBillPugh();
    }

    public static SingletonBillPugh getInstance() {
        return SingletonHelper.INSTANCE;
    }
}
