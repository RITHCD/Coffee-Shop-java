public class CoffeeShop {
    String shopName;
    MenuItem[] menu;
    int menuCount;

    public CoffeeShop(String shopName, int maxMenuItems) {
        this.shopName = shopName;
        menu = new MenuItem[maxMenuItems];
        menuCount = 0;
    }
    public void addMenuItem(String name, double price) {
        if (menuCount < menu.length) {
            menu[menuCount] = new MenuItem(name, price);
            menuCount++;
        } else {
            System.out.println("Menu is full. Cannot add more items.");
        }
    }
    public void printMenu() {
        System.out.println(shopName + " Menu:");
        for (int i = 0; i < menuCount; i++) {
            menu[i].print();
        }
    }
    public MenuItem getMenuItem(String name) {
        for (int i = 0; i < menuCount; i++) {
            if (menu[i].name.equals(name)) {
                return menu[i];
            }
        }
        System.out.println("Menu item not found: " + name);
        return null;
    }
    public Order createOrder(int maxItems) {
        return new Order(maxItems);
    }
}
