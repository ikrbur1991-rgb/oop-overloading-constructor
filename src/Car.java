public class Car {
    private String color;
    private String model;
    private double price;
    private boolean automatic;

    public Car() {
    }

    public Car(String color, String model, double price, boolean automatic) {
        this.color = color;
        this.model = model;
        this.price = price;
        this.automatic = automatic;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAutomatic() {
        return automatic;
    }

    public void setAutomatic(boolean automatic) {
        this.automatic = automatic;
    }

    public String getTransmissionType() {
        return automatic ? "Avtomat" : "Mexanik";
    }

    public String getInfo() {
        return "Model: " + model
                + ", Rang: " + color
                + ", Narx: " + price
                + ", Uzatmalar qutisi: " + getTransmissionType();
    }
}