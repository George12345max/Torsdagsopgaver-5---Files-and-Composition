package task1;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Customer> customers = new ArrayList<>();

        customers.add(new Customer("John", "Doe", "jdoe"));
        customers.add(new Customer("Jane", "Smith", "jsmith"));
        customers.add(new Customer("Alice", "Johnson", "ajohnson"));

        printCustomers(customers);
    }

    public static void printCustomers(ArrayList<Customer> customers) {
        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }
}