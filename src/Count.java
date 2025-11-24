import java.util.Scanner;

public class Count {

   public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);

       System.out.println("enter with a number: ");
       int number = scanner.nextInt();

       int n = 1;
       while(n <= number) {
           System.out.println(n);
           n++;
       }
    }
}
