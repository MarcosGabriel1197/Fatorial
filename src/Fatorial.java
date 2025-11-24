import java.util.Scanner;

public class Fatorial {

   public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);

       System.out.println("Enter with a number: ");
       int n = scanner.nextInt();

       int result = 1;
       int c = 1;
       while(c <= n){
           result = result * c;
           c++;
       }
       System.out.println(result);

       scanner.close();
    }
}
