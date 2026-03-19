import java.util.*;

class Bill {
    int id;
    Date date;
    double total;

    Bill(int id, double total) {
        this.id = id;
        this.total = total;
        this.date = new Date();
    }
}