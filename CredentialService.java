package Credentials;

public class CredentialService {

    public void showCredentials(Employee emp) {
        System.out.println("\nDear " + capitalize(emp.getFirstName()) + ", your generated credentials are:");
        System.out.println("Email    ---> " + emp.getEmail());
        System.out.println("Password ---> " + emp.getPassword());
    }

    private String capitalize(String str) {
        if (str == null || str.length() == 0) return str;
        return str.substring(0,1).toUpperCase() + str.substring(1);
    }
}
