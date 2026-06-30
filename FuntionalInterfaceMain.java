import java.util.Random;
import java.util.function.IntBinaryOperator;

public class FuntionalInterfaceMain {

    public static void main(String[] args) {
        Greeting greeting = new HelloGreeting();
        greeting.sayHello();

        Greeting greeting2 = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Hello from anonymous class!");
            }
        };
        greeting2.sayHello();

        Greeting greeting3 = () -> System.out.println("Hello from lambda!");
        greeting3.sayHello();

        Calculator calculator = (int a, int b) -> {
            Random random = new Random();
            int randomValue = random.nextInt(10);
            return a * b + randomValue;
        };
        // Calculator calculator = (a, b) -> a + b;
        int result = calculator.calculate(5, 3);
        System.out.println("Result of calculation: " + result);

        IntBinaryOperator calculator2 = (int a, int b) -> {
            Random random = new Random();
            int randomValue = random.nextInt(10);
            return a * b + randomValue;
        };
        // Calculator calculator = (a, b) -> a + b;
        int result2 = calculator2.applyAsInt(5, 3);
        System.out.println("Result of calculation: " + result2);
    }
}
