package shop;

public class Employee extends User {
    private String role;
    public Employee(String name, String email, String password, String role) {
        super(name, email, password);
        this.role=role;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
