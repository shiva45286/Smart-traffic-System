import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

public class OrderSystem {

    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
                new Order(1, "Rahul", 600, 4.5, 3),
                new Order(2, "Priya", 300, 4.2, 2),
                new Order(3, "Amit", 800, 3.8, 6),
                new Order(4, "Neha", 1200, 4.7, 8)
        );


        List<String> result = orders.stream()
                .filter(o -> o.amount > 500 && o.rating >= 4)
                .map(o -> {
                    double discount = (o.distance < 5) ? 0.10 : 0.05;
                    double finalAmount = o.amount - (o.amount * discount);
                    return o.id + " -> " + o.name + " -> " + finalAmount;
                })
                .collect(Collectors.toList());


        result.forEach(System.out::println);
    }
}