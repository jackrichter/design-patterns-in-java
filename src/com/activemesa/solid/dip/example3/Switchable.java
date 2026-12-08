package com.activemesa.solid.dip.example3;

/// # ***DIP - Dependency Inversion Principle***
public interface Switchable {
    void turnOn();
    void turnOff();
}

class LightBulb implements Switchable {

    @Override
    public void turnOn() {
        System.out.println("LightBulb turned on");
    }

    @Override
    public void turnOff() {
        System.out.println("LightBulb turned off");
    }
}

class Switch {
    private Switchable device;      // Key for Dependency Inversion Principle
    private boolean isOn = false;

    public Switch(Switchable device) {
        this.device = device;
    }

    public void toggle() {
        if (isOn) {
            device.turnOff();
            isOn = false;
            System.out.println("Switched off");
        } else {
            device.turnOn();
            isOn = true;
            System.out.println("Switched on");
        }
    }
}
