package Credentials;

public class EmailGenerator {
    public static String generateEmailAddress(String firstName, String lastName, String department) {
        return firstName.toLowerCase() + lastName.toLowerCase() + "@" + department.toLowerCase() + ".skit.ac.in";
    }
}

