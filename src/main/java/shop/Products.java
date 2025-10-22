package shop;

import java.util.UUID;

public class Products {

    private final String id;
    private Integer count;
    private String name;
    private float cost;
    public Products(Integer count, String name, float cost) {
        this.id = UUID.randomUUID().toString();
        this.count = count;
        this.name = name;
        this.cost = cost;
    }

    public String getId() {
        return id;
    }


    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getCost() {
        return cost;
    }

    public void setCost(float cost) {
        this.cost = cost;
    }
}
