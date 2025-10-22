package shop;


public class Customer extends User{
    private float balance;
    public Customer(String name, String email, String password, float balance) {
        super(name, email, password);
        this.balance = balance;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }
    public void addBalance(float money) {
        this.balance += money;
    }
    public void deductBalance(float money) {
        this.balance -= money;
    }
}
