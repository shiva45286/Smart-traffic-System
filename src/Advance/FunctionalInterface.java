package Advance;
import java.util.function.Predicate;

@java.lang.FunctionalInterface
interface MyInterface {
    void show(String msg);
}

public class FunctionalInterface {
    public static void main(String[] args) {
        MyInterface obj = (msg) -> System.out.println(msg);
        obj.show("Hello");
    }
}
