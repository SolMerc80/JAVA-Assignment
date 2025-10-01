import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 4, 5, 20, 30, 6);

        List<Integer> divisibleByFive = numbers.stream()
                .filter(n -> n % 5 == 0)
                .toList();

        System.out.println("Numbers divisible by 5: " + divisibleByFive);
    }
}
