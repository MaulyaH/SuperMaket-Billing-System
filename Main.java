import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        DataStore.users.add(new Admin("admin@gmail.com","123"));
        DataStore.users.add(new Customer("user@gmail.com","123"));

        DataStore.products.add(new Product(1,"Rice",50,20));
        DataStore.products.add(new Product(2,"Milk",30,10));
        DataStore.products.add(new Product(3,"Sugar",45,15));
        DataStore.products.add(new Product(4,"Oil",120,25));
        DataStore.products.add(new Product(5,"Bread",40,12));
        DataStore.products.add(new Product(6,"Eggs",6,50));
        DataStore.products.add(new Product(7,"Butter",55,10));
        DataStore.products.add(new Product(8,"Cheese",80,8));
        DataStore.products.add(new Product(9,"Salt",20,30));
        DataStore.products.add(new Product(10,"Tea",150,18));

        while (true) {

            System.out.println("\n1.Login 2.Exit");
            int ch = sc.nextInt();

            if (ch == 2) break;

            System.out.print("Email: ");
            String e = sc.next();

            System.out.print("Password: ");
            String p = sc.next();

            User user = AuthService.login(e,p);

            if (user == null) {
                System.out.println("Invalid!");
                continue;
            }

            if (user instanceof Admin)
                adminMenu();
            else
                customerMenu((Customer) user);
        }
    }

    static void adminMenu() {

        while (true) {
            System.out.println("\n--- ADMIN ---");
            System.out.println("1.Add Product 2.View 3.Delete 4.Reports 5.Logout");
            int ch = sc.nextInt();

            if (ch == 5) break;

            switch (ch) {
                case 1 -> InventoryService.addProduct(sc);
                case 2 -> InventoryService.viewProducts();
                case 3 -> {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    InventoryService.delete(id);
                }
                case 4 -> {
                    System.out.println("1.Low Stock 2.Unsold 3.Top Customers");
                    int r = sc.nextInt();
                    if (r==1) ReportService.lowStock();
                    else if (r==2) ReportService.unsold();
                    else ReportService.topCustomers();
                }
            }
        }
    }

    static void customerMenu(Customer c) {

        while (true) {
            System.out.println("\n--- CUSTOMER ---");
            System.out.println("1.View Products 2.Add to Cart 3.View Cart 4.Pay 5.History 6.Logout");
            int ch = sc.nextInt();

            if (ch == 6) break;

            switch (ch) {
                case 1 -> InventoryService.viewProducts();
                case 2 -> {
                    System.out.print("Product ID: ");
                    int id = sc.nextInt();
                    Product p = InventoryService.get(id);

                    if (p == null) {
                        System.out.println("Invalid!");
                        break;
                    }

                    System.out.print("Qty: ");
                    int q = sc.nextInt();
                    CartService.add(p,q);
                }
                case 3 -> CartService.viewCart();
                case 4 -> PaymentService.pay(c);
                case 5 -> {
                    for (Bill b : c.history)
                        System.out.println("Bill "+b.id+" Rs."+b.total+" "+b.date);
                }
            }
        }
    }
}