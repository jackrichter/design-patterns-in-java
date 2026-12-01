package com.activemesa.solid.isp;

import java.util.Scanner;

/// # ***ISP - Interface Segregation Principle***
/// ***NO Fat Interfaces.***
/// ***Implement just what the client needs***
class Document {
    // Do something useful
}

interface Machine {
    void print(Document d);
    void fax(Document d) throws Exception;
    void scan(Document d) throws Exception;
}

///Ok if you need a multifunction machine
class MultiFunctionPrinter implements Machine {

    @Override
    public void print(Document d) {
        //
    }

    @Override
    public void fax(Document d) throws Exception {
        //
    }

    @Override
    public void scan(Document d) throws Exception {
        //
    }
}

/// Now the problem starts. It's a printer without fax and scan
class OldFashionedPrinter implements Machine {

    @Override
    public void print(Document d) {
        // yep
    }

    // No usage
    @Override
    public void fax(Document d) throws Exception {
        throw new Exception();
    }

    // No usage
    @Override
    public void scan(Document d) throws Exception {
        throw new Exception();
    }

    /// ***The right way to do it - Specialized Interfaces***\
    /// ***Think: YAGNI - You Ain't Going to Need It***
    interface Printer {
        void print(Document d);
    }

    interface Scanner {
        void scan(Document d);
    }

    /// ***Implementations***
    class JustAPrinter implements Printer
    {
        @Override
        public void print(Document d) {
            //
        }
    }

    class Photocopier implements Printer, Scanner
    {
        @Override
        public void print(Document d) {
            //
        }

        @Override
        public void scan(Document d) {
            //
        }
    }

    /// ***Another way to do it - Combined Interface, if there is a suitable implementing class***
    interface MultiFunctionDevice extends Printer, Scanner {
    }

    /// ***Implementation (using Decorator Design Pattern - Composition)***
    class MultiFunctionMachine implements MultiFunctionDevice {

        // compose this out of several modules - Decorator Design Pattern
        private Printer printer;
        private Scanner scanner;

        public MultiFunctionMachine(Printer printer, Scanner scanner) {
            this.printer = printer;
            this.scanner = scanner;
        }

        @Override
        public void print(Document d) {
            printer.print(d);
        }

        @Override
        public void scan(Document d) {
            scanner.scan(d);
        }
    }
}



