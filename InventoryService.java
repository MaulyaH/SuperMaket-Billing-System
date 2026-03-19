import java.util.*;

class InventoryService {

    static void addProduct(Scanner sc) {
        System.out.print("ID: "); int id = sc.nextInt();
        System.out.print("Name: "); String name = sc.next();
        System.out.print("Price: "); double price = sc.nextDouble();
        System.out.print("Qty: "); int qty = sc.nextInt();

        DataStore.products.add(new Product(id, name, price, qty));
    }

    static void viewProducts() {
        for (Product p : DataStore.products)
            System.out.println(p.id+" "+p.name+" Rs."+p.price+" Qty:"+p.qty);
    }

    static Product get(int id) {
        for (Product p : DataStore.products)
            if (p.id == id) return p;
        return null;
    }

    static void delete(int id) {
        DataStore.products.removeIf(p -> p.id == id);
    }
}