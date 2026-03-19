import java.util.*;

class Customer extends User {
    double credit = 1000;
    int loyaltyPoints = 0;
    List<Bill> history = new ArrayList<>();

    Customer(String e, String p) {
        super(e, p);
    }
}