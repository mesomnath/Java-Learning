class Laptop {
    private String model; // Encapsulated attribute

    public Laptop(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    void laptopInfo() {
        System.out.println("This is a general laptop: " + getModel());
    }
}

class GamingLaptop extends Laptop {
    private String graphicsCard;

    public GamingLaptop(String model, String graphicsCard) {
        super(model);
        this.graphicsCard = graphicsCard;
    }

    void gamingFeatures() {
        System.out.println("Gaming Laptop has high-end graphics: " + graphicsCard);
    }

    @Override
    void laptopInfo() {
        System.out.println("This is a Gaming laptop: " + getModel());
    }
}

class BusinessLaptop extends Laptop {
    private int batteryLife;

    public BusinessLaptop(String model, int batteryLife) {
        super(model);
        this.batteryLife = batteryLife;
    }

    void businessFeatures() {
        System.out.println("Business Laptop has long battery life: " + batteryLife + " hours");
    }
}

class oops {
    public static void main(String[] args) {
        // Create an object of GamingLaptop
        GamingLaptop gaming = new GamingLaptop("Predator", "Nvidia RTX 3080");
        gaming.laptopInfo(); // Polymorphism in action: calls the overridden method
        gaming.gamingFeatures();

        // Create an object of BusinessLaptop
        BusinessLaptop business = new BusinessLaptop("ThinkPad", 12);
        business.laptopInfo(); //Inherited method from Laptop class
        business.businessFeatures();
    }
}