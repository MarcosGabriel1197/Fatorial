import java.util.Scanner;

public class Note {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter with your first degrade: ");
        int note1 = scanner.nextInt();

        System.out.println("Enter with your second degrade: ");
        int note2 = scanner.nextInt();

        System.out.println("Enter with your third degrade: ");
        int note3 = scanner.nextInt();

        System.out.println("Enter with your last degrade: ");
        int note4 = scanner.nextInt();

        int media = (note1 + note2 + note3 + note4) / 4;

        System.out.println("The final note is " + media);

        scanner.close();
    }


}
