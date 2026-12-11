package com.activemesa.creational.singelton.serialize;

import java.io.*;

/// # ***Check if hashcode is the same after de-serialization***
public class SerializationSingletonTest {

    static void main(String[] args) {
        // Two Singleton references to see if they point to the same object after de-serialization
        Singleton singleton1 = Singleton.getInstance();
        Singleton singleton2 = null;

        try {
            // Serialize
            ObjectOutputStream oos =
                    new ObjectOutputStream(new FileOutputStream("D:/Udemy9/Java-Master-SOLID-Principles-and-Top-Design-Patterns/Serialized/singleton.ser"));
            oos.writeObject(singleton1);
            oos.close();  // Ensure all data is flushed and stream is closed

            // Deserialize
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("D:/Udemy9/Java-Master-SOLID-Principles-and-Top-Design-Patterns/Serialized/singleton.ser"));
            singleton2 = (Singleton) ois.readObject();
            ois.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Check if hashcode is the same
        System.out.println("Singleton1 hashCode: " + singleton1.hashCode());
        System.out.println("Singleton2 hashCode: " + singleton2.hashCode());
    }
}
