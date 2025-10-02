package task2;

public class Main {
    public static void main(String[] args) {
        // create Cafe object
        Cafe cafe = new Cafe();

        // load coffee names into list
        cafe.loadMenuData();

        // print the coffee menu
        System.out.println("Coffee menu:");
        for (String coffee : cafe.getCoffeeMenu()) {
            System.out.println(coffee);
        }
    }
}
