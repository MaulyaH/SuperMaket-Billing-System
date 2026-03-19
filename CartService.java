import java.util.*;

class CartService {
    static List<CartItem> cart = new ArrayList<>();

    static void add(Product p, int q) {
        for (CartItem c : cart) {
            if (c.p.id == p.id) {
                c.qty += q;
                return;
            }
        }
        cart.add(new CartItem(p, q));
    }

    static void viewCart() {
        for (CartItem c : cart)
            System.out.println(c.p.name+" x "+c.qty);
    }

    static void clear() {
        cart.clear();
    }
}