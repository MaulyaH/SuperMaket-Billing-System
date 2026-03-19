class Product {
    int id;
    String name;
    double price;
    int qty;
    int sold = 0;

    Product(int i, String n, double p, int q) {
        id = i; name = n; price = p; qty = q;
    }
}