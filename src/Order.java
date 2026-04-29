public class Order {
    int id;
    String name;
    double amount;
    double rating;
    double distance;

    Order(int id, String name, double amount, double rating, double distance) {
        this.id = id;
        this.name=name;
        this.amount=amount;
        this.rating=rating;
        this.distance=distance;
    }
}

//processing using stream
