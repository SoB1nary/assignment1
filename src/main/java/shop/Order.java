package shop;
import shop.Customer;
import shop.Products;

import java.util.UUID;

public class Order {
    private String id;
    private Customer customer;
    private Products product;
    private boolean is_complete=false;
    public Order(Customer customer, Products product) {
        this.id= UUID.randomUUID().toString();
        this.customer = customer;
        this.product = product;
        if (product.getCount()>=0){
            product.setCount(product.getCount() - 1);
            customer.deductBalance(product.getCount());
            this.is_complete=true;
        }
    }
    public void complete(){
        if (product.getCount()>=0){
            product.setCount(product.getCount() - 1);
            customer.deductBalance(product.getCount());
            this.is_complete=true;
        }
    }
    public String getId() {
        return id;
    }
    public boolean is_complete() {
        return is_complete;
    }

    @Override
    public String toString() {
        return("customer: "+customer.getName()+", product: "+product.getName()+", is_complete: "+is_complete);
    }
}
