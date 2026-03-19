class ReportService {

    static void lowStock() {
        for (Product p : DataStore.products)
            if (p.qty < 5)
                System.out.println(p.name);
    }

    static void unsold() {
        for (Product p : DataStore.products)
            if (p.sold == 0)
                System.out.println(p.name);
    }

    static void topCustomers() {
        for (User u : DataStore.users) {
            if (u instanceof Customer c)
                System.out.println(c.email+" Bills:"+c.history.size());
        }
    }
}