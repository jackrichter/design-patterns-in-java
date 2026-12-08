package com.activemesa.solid.lsp.example3;

/// # ***ISP - Interface Segregation Principle***
public interface Workable {
    void work();
}

interface Eatable {
    void eat();
}

class HumanWorker implements Workable, Eatable {

    @Override
    public void work() {
        // ...
    }

    @Override
    public void eat() {
        // ...
    }
}

class RobotWorker implements Workable {

    @Override
    public void work() {
        // ...
    }
}
