package githubaction.springdemo;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public int add(int a, int b) {
        System.out.println("Adding " + a + " and " + b);
        return a + b;
    }

    public int multiply(int a, int b) {
        System.out.println("Multiplying " + a + " and " + b);
        return a * b;
    }

    public int subtract(int a, int b) {
        System.out.println("Subtracting " + b + " from " + a);
        return a - b;
    }

    public double discount(double price, double percentage) {
        System.out.println("Calculating discount for price: " + price + " and percentage: " + percentage);
        if (price < 0 || percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Invalid input");
        }

        return price - (price * percentage / 100);
    }
}