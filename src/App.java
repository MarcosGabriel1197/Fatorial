import java.util.Scanner;

public class App {

    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("enter with a number ");
            int number = scanner.nextInt();

            System.out.println("enter with another number ");
            int number2 = scanner.nextInt();

            System.out.println("enter with a last number ");
            int number3 = scanner.nextInt();

            int biggest = Math.max(number, Math.max(number2, number3));
            System.out.println("The biggest number is: " + biggest);

            scanner.close();
        }
    }
