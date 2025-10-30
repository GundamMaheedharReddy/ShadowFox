import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    String name, phone, email;

    Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String toString() {
        return "Name: " + name + ", Phone: " + phone + ", Email: " + email;
    }
}

public class ContactManager {
    static ArrayList<Contact> contacts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Contact Management System =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addContact();     break;
                case 2: viewContacts();   break;
                case 3: updateContact();  break;
                case 4: deleteContact();  break;
                case 5: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
    }

    static void addContact() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        
        contacts.add(new Contact(name, phone, email));
        System.out.println("Contact added successfully!");
    }

    static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found!");
            return;
        }
        System.out.println("\n--- Contact List ---");
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println((i + 1) + ". " + contacts.get(i));
        }
    }

    static void updateContact() {
    viewContacts();
    if (contacts.isEmpty()) return;
    
    System.out.print("Enter contact number to update: ");
    int index = sc.nextInt() - 1;
    sc.nextLine(); // consume newline
    
    if (index < 0 || index >= contacts.size()) {
        System.out.println("Invalid contact number!");
        return;
    }

    Contact c = contacts.get(index);
    int choice;
    do {
        System.out.println("\nEditing Contact: " + c.name);
        System.out.println("1. Update Name");
        System.out.println("2. Update Phone");
        System.out.println("3. Update Email");
        System.out.println("4. Show Updated Contact");
        System.out.println("5. Exit Update Menu");
        System.out.print("Enter your choice: ");
        choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter new name: ");
                c.name = sc.nextLine();
                System.out.println("Name updated successfully!");
                break;

            case 2:
                System.out.print("Enter new phone: ");
                c.phone = sc.nextLine();
                System.out.println("Phone updated successfully!");
                break;

            case 3:
                System.out.print("Enter new email: ");
                c.email = sc.nextLine();
                System.out.println("Email updated successfully!");
                break;

            case 4:
                System.out.println("Updated Contact: " + c);
                break;

            case 5:
                System.out.println("Exiting update menu...");
                break;

            default:
                System.out.println("Invalid choice! Try again.");
        }
    } while (choice != 5);
}


    static void deleteContact() {
        viewContacts();
        if (contacts.isEmpty()) return;
        
        System.out.print("Enter contact number to delete: ");
        int index = sc.nextInt() - 1;
        
        if (index < 0 || index >= contacts.size()) {
            System.out.println("Invalid contact number!");
            return;
        }

        contacts.remove(index);
        System.out.println("Contact deleted successfully!");
    }
}
