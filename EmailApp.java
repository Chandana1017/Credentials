package Credentials;

import java.util.Scanner;

public class EmailApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CredentialService service = new CredentialService();

        System.out.print("Enter First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = sc.nextLine();

        System.out.print("Enter Department (tech/admin/hr/legal): ");
        String department = sc.nextLine();

        Employee emp = new Employee(firstName, lastName);
        emp.setDepartment(department);

        // Generate credentials using other classes
        String email = EmailGenerator.generateEmailAddress(firstName, lastName, department);
        String password = PasswordGenerator.generatePassword();

        emp.setEmail(email);
        emp.setPassword(password);

        service.showCredentials(emp);

        // Password change option
        System.out.print("\nDo you want to change your password? (yes/no): ");
        String choice = sc.nextLine();
        if (choice.equalsIgnoreCase("yes")) {
            System.out.print("Enter new password: ");
            String newPassword = sc.nextLine();
            emp.setPassword(newPassword);
            System.out.println("Password updated successfully.");
            System.out.println("New Password ---> " + emp.getPassword());
        }

        sc.close();
    }
}
