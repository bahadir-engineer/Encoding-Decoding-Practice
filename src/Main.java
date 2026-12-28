import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please, enter the choice: 1)Encode  2)Decode");
        char choice = scanner.nextLine().charAt(0);
        while (choice != '1' && choice != '2') {
            System.out.println("Wrong choice! Please again choose");
            choice = scanner.nextLine().charAt(0);
        }

        switch (choice) {
            case '1':
                System.out.println("Please, enter the word");
                String word = scanner.nextLine();
                CodingStandards.encode(word);
                break;
            case '2':
                System.out.println("Please, enter the bytes");
                byte[] bytes = scanner.nextLine().getBytes();
                CodingStandards.decode(bytes);
                break;
        }
    }
}
