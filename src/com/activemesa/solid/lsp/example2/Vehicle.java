/// # ***LSP - Liskov Substitution Principle***
static abstract class Vehicle {
    abstract void move();
}

static abstract class FuelVehicle extends Vehicle {
    abstract void refuel();
}

static abstract class ElectricVehicle extends Vehicle {
    abstract void charge();
}

static class ElectricCar extends ElectricVehicle {

    @Override
    void charge() {
        System.out.println("Charging battery...");
    }

    @Override
    void move() {
        System.out.println("Moving...");
    }
}

static class PetrolCar extends FuelVehicle {

    @Override
    void refuel() {
        System.out.println("Refilling petrol...");
    }

    @Override
    void move() {
        System.out.println("Moving...");
    }
}

public static void serviceFuelVehicle(FuelVehicle vehicle) {
    vehicle.refuel();
    //
}

public static void serviceElectricVehicle(ElectricVehicle vehicle) {
    vehicle.charge();
    //
}

void main() {
    ElectricCar electricCar = new ElectricCar();
    serviceElectricVehicle(electricCar);

    PetrolCar petrolCar = new PetrolCar();
    serviceFuelVehicle(petrolCar);
}