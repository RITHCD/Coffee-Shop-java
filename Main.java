public class Main {
    public static void main(String[] args) {
        CoffeeShop shop = new CoffeeShop("Java Beans", 5);
        shop.addMenuItem("Espresso", 2.50);
        shop.addMenuItem("Latte", 3.50);
        shop.addMenuItem("Cappuccino", 3.00);
        shop.addMenuItem("Mocha", 4.00);
        shop.addMenuItem("Americano", 2.00);

        shop.printMenu();

        Order order = shop.createOrder(3);
        order.addItem(shop.getMenuItem("Espresso"));
        order.addItem(shop.getMenuItem("Latte"));
        order.addItem(shop.getMenuItem("Mocha"));

        order.printOrder();
    }
}
