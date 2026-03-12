import java.util.Scanner;

class Contact {
    String name;
    String phone;
    String email;
    Contact next;

    Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.next = null;
    }
}

class ContactList {

    Contact head = null;

    // Insert Contact
    void addContact(String name, String phone, String email) {

        Contact newContact = new Contact(name, phone, email);

        if (head == null) {
            head = newContact;
        } else {

            Contact temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newContact;
        }

        System.out.println("Contact Added Successfully");
    }

    // Display Contacts
    void displayContacts() {

        if (head == null) {
            System.out.println("No Contacts Found");
            return;
        }

        Contact temp = head;

        while (temp != null) {
            System.out.println("Name: " + temp.name);
            System.out.println("Phone: " + temp.phone);
            System.out.println("Email: " + temp.email);
            System.out.println("---------------------");

            temp = temp.next;
        }
    }

    // Search Contact
    void searchContact(String name) {

        Contact temp = head;

        while (temp != null) {

            if (temp.name.equalsIgnoreCase(name)) {
                System.out.println("Contact Found");
                System.out.println("Phone: " + temp.phone);
                System.out.println("Email: " + temp.email);
                return;
            }

            temp = temp.next;
        }

        System.out.println("Contact Not Found");
    }

    // Delete Contact
    void deleteContact(String name) {

        if (head == null) {
            System.out.println("No Contacts Available");
            return;
        }

        if (head.name.equalsIgnoreCase(name)) {
            head = head.next;
            System.out.println("Contact Deleted");
            return;
        }

        Contact temp = head;

        while (temp.next != null) {

            if (temp.next.name.equalsIgnoreCase(name)) {
                temp.next = temp.next.next;
                System.out.println("Contact Deleted");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Contact Not Found");
    }
}

public class ContactManagementDSA {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ContactList list = new ContactList();

        int choice;

        do {

            System.out.println("\n---- Contact Management System ----");
            System.out.println("1. Add Contact");
            System.out.println("2. Display Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    list.addContact(name, phone, email);
                    break;

                case 2:
                    list.displayContacts();
                    break;

                case 3:

                    System.out.print("Enter Name to Search: ");
                    String search = sc.nextLine();

                    list.searchContact(search);
                    break;

                case 4:

                    System.out.print("Enter Name to Delete: ");
                    String del = sc.nextLine();

                    list.deleteContact(del);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);
    }
}