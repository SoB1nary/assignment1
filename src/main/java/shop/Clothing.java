package shop;

public class Clothing extends Products {
    private String brand;
    public Clothing(String brand, Integer count, String name, float cost) {
        super(count, name, cost);
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }
}
