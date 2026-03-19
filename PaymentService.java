class PaymentService {

    static void pay(Customer c) {

        double total = 0;

        for (CartItem item : CartService.cart) {
            total += item.p.price * item.qty;
        }

        System.out.println("Total: Rs."+total);

        if (total > c.credit) {
            System.out.println("Not enough balance!");
            return;
        }

        if (total >= 5000) {
            c.credit += 100;
        } else {
            c.loyaltyPoints += total / 100;
        }

        if (c.loyaltyPoints >= 50) {
            c.credit += 100;
            c.loyaltyPoints -= 50;
        }

        for (CartItem item : CartService.cart) {
            item.p.qty -= item.qty;
            item.p.sold += item.qty;
        }

        c.credit -= total;

        Bill b = new Bill(DataStore.billCounter++, total);
        c.history.add(b);

        System.out.println("Payment Success!");
        System.out.println("Remaining Credit: "+c.credit);

        CartService.clear();
    }
}