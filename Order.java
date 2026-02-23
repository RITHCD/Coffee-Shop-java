public class Order {
    MenuItem[] items;
    int count;

    public Order() {
        this(10); // Default size of 10
    }
    public Order(int maxItems){
        items = new MenuItem[maxItems];
        count = 0;
    }
    public void addItem(MenuItem item) {
        
        if (count < items.length) {
            items[count] = item;
            count++;
        } else {
            System.out.println("Order is full. Cannot add more items.");
        }
    }
    public double getTotal() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += items[i].price;
        }
        return total;
    }
    public void printOrder() {
        System.out.println("Order:");
        for (int i = 0; i < count; i++) {
            items[i].print();
        }
        System.out.println("Total: $" + getTotal());
    }
}
