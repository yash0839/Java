package OOP.Encapsulation;

public class Samsung {

    private String brand = "samsung";
    private String model;
    private double price;

    public Samsung() {

    }

    public Samsung(String model, double price) {
        super();
        this.model = model;
        this.price = price;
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

    public String getBrand() {
        return brand;
    }

    public String display() {
        return "Samsung [brand=" + brand +
               ", model=" + model +
               ", price=" + price + "]";
    }
}