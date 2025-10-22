package shop;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    static ArrayList<User> users = new ArrayList<User>();
    static ArrayList<Products> products = new ArrayList<Products>();
    static ArrayList<Order> orders = new ArrayList<Order>();
    public static void main(String[] args) {
        System.out.println("Hello.");
        boolean cancel=false;
        while (!cancel) {
            switch (new Scanner(System.in).nextLine()){
                case "create employee":{
                    String name;
                    String email;
                    String password;
                    User user;
                    System.out.println("Please enter user name: ");
                    name=new Scanner(System.in).nextLine();
                    System.out.println("Please enter user email: ");
                    email=new Scanner(System.in).nextLine();
                    System.out.println("Please enter user role: ");
                    String role=new Scanner(System.in).nextLine();
                    System.out.println("Please enter user password: ");
                    password=new Scanner(System.in).nextLine();
                    user=new Employee(name, email, password, role);
                    users.add(user);
                    break;
                }
                case "create customer":{
                    String name;
                    String email;
                    String password;
                    User user;
                    System.out.println("Please enter user name: ");
                    name=new Scanner(System.in).nextLine();
                    System.out.println("Please enter user email: ");
                    email=new Scanner(System.in).nextLine();
                    System.out.println("Please enter user balance: ");
                    float balance=new Scanner(System.in).nextFloat();
                    System.out.println("Please enter user password: ");
                    password=new Scanner(System.in).nextLine();
                    user=new Customer(name, email, password, balance);
                    users.add(user);
                    break;
                }

                case "create product":{
                    String name;
                    float cost;
                    Integer count;

                    System.out.println("Please enter product name: ");
                    name=new Scanner(System.in).nextLine();
                    System.out.println("Please enter product cost: ");
                    cost=new Scanner(System.in).nextFloat();
                    System.out.println("Please enter product count: ");
                    count=new Scanner(System.in).nextInt();
                    System.out.println("Please enter product type: ");
                    switch (new Scanner(System.in).nextLine()){
                        case "book":{
                            String value;
                            System.out.println("Please enter book author: ");
                            value=new Scanner(System.in).nextLine();
                            products.add(new Book(count, name, cost, value));
                            break;
                        }
                        case "electronic":{
                            float value;
                            System.out.println("Please enter power level: ");
                            value=new Scanner(System.in).nextFloat();
                            products.add(new Electronics(count, name, cost, value));
                        }
                        case "clothing":{
                            String value;
                            System.out.println("Please enter brand: ");
                            value=new Scanner(System.in).nextLine();
                            products.add(new Clothing(value, count, name, cost));
                        }
                        default:{
                            System.out.println("Invalid input");
                        }
                    }
                    break;


                }
                case "create order":{
                    String customerName;
                    String productName;
                    boolean customer_exists=false;
                    boolean product_exists=false;
                    Customer customer = null;
                    Products product = null;
                    Order order;

                    System.out.println("Please enter customer name: ");
                    customerName=new Scanner(System.in).nextLine();
                    System.out.println("Please enter product name: ");
                    productName=new Scanner(System.in).nextLine();


                    for (User user: users) {
                        if ((Objects.equals(user.getName(), customerName)) && (user instanceof Customer)) {
                           customer_exists=true;
                           customer= (Customer) user;
                           break;
                        }
                    }
                    for (Products product1: products) {
                        if (Objects.equals(product1.getName(), productName)){
                            product_exists=true;
                            product = product1;
                            break;
                        }
                    }
                    if (customer_exists&&product_exists){
                        order=new Order(customer, product);
                        orders.add(order);
                        System.out.println("Order has been created.");

                    }
                    else {
                        System.out.println("Customer or Product doesn't exist.");
                    }
                    break;
                }
                case "cancel": {
                    cancel = true;
                    break;
                }
                case "view orders": {
                    for (Order order: orders) {
                        System.out.println(order);
                        break;
                    }
                }
                default: {
                    System.out.println("Invalid input");
                }
            }
        }
    }
}
