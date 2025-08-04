package Credentials;

public class Employee {
    private String firstName;
    private String lastName;
    private String department;
    private String email;
    private String password;

    // Constructor
    public Employee(String firstName, String lastName) {
        this.firstName = firstName.toLowerCase();
        this.lastName = lastName.toLowerCase();
    }

    // Getters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getDepartment() { return department; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    // Setters
    public void setDepartment(String department) { this.department = department.toLowerCase(); }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
}
