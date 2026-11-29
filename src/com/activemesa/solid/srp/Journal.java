package com.activemesa.solid.srp;

import java.io.PrintStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/// # ***Demonstrates SRP - Single Responsibility Principle***
class Journal {

    private final List<String> entries = new ArrayList<>();
    private static int count = 0;

    public void addEntry(String text) {
        entries.add(String.valueOf(++count) + ": " + text);
    }

    public void removeEntry(int index) {
        entries.remove(index);
    }

    @Override
    public String toString() {
        return String.join(System.lineSeparator(), entries);
    }

    // Here we break SRP!
//    public void save(String filename) throws Exception
//    {
//        try (PrintStream out = new PrintStream(filename))
//        {
//            out.println(toString());
//        }
//    }

//    public void load(String filename) {}
//    public void load(URL url) {}

}

class Persistence {

    public void saveToFile(Journal journal, String fileName, boolean overwrite)
            throws Exception {
        try (PrintStream out = new PrintStream(fileName)) {
            out.println(journal.toString());
        }
    }

    public void load(Journal journal, String filename) {}
    public void load(Journal journal, URL url) {}
}

class SRPDemo {

    static void main(String[] args) throws Exception {
        Journal j = new Journal();
        j.addEntry("I cried today");
        j.addEntry("I ate pasta");
        System.out.println(j);

        Persistence p = new Persistence();
        String fileName = "D:\\Udemy9\\Design-Patterns-in-Java\\journal.txt";
        p.saveToFile(j, fileName, true);

        // Windows!
        Runtime.getRuntime().exec("notepad.exe " + fileName);
    }
}