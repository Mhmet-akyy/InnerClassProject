public class Employee {
    private String firstName;
    private String lastName;
    private ContactInfo contactInfo; // Inner class instance

    // Constructor for Employee
    public Employee(String firstName, String lastName, String phone, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.contactInfo = new ContactInfo(phone, email); // Inner class created
    }

    // Method to display employee info
    public void displayEmployeeInfo() {
        System.out.println("Employee: " + firstName + " " + lastName);
        contactInfo.displayContactInfo(); // Inner class method
    }

    // Inner Class (only accessible within Employee)
    private class ContactInfo {
        private String phoneNumber;
        private String email;

        public ContactInfo(String phoneNumber, String email) {
            this.phoneNumber = phoneNumber;
            this.email = email;
        }

        public void displayContactInfo() {
            System.out.println("Phone: " + phoneNumber);
            System.out.println("Email: " + email);
        }
    }

    // Main method for testing
    public static void main(String[] args) {
        Employee emp1 = new Employee("Ahmet", "Yılmaz", "0533-123-4567", "ahmet@example.com");
        Employee emp2 = new Employee("Ayşe", "Demir", "0544-987-6543", "ayse@example.com");

        emp1.displayEmployeeInfo();
        System.out.println("-----------------------");
        emp2.displayEmployeeInfo();
    }
}
