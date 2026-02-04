class Vehicle {
    private String modelName;

    public Vehicle(String modelName) {
        this.modelName = modelName;
        System.out.println("Vehicle constructor called");
    }

    public String getModelName() {
        return modelName;
    }

    public void startEngine() {
        System.out.println("Vehicle engine started");
    }
}

class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String modelName, int numberOfDoors) {
        super(modelName); // Calling the Vehicle constructor
        this.numberOfDoors = numberOfDoors;
        System.out.println("Car constructor called");
    }

    @Override
    public void startEngine() {
        super.startEngine(); // Calling the Vehicle's startEngine() method
        System.out.println("Car engine started");
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }
}

class Abstractor {
    public static void main(String[] args) {
        Car myCar = new Car("Sedan", 4);
        System.out.println("Model: " + myCar.getModelName());
        System.out.println("Doors: " + myCar.getNumberOfDoors());
        myCar.startEngine();
    }
}