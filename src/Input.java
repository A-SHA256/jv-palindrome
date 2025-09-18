import java.util.Scanner;

public class Input {
    private final Scanner scanner = new Scanner(System.in);

    public String word() {
        while (true) {
            System.out.print("Enter a word to check: ");
            if (!scanner.hasNext()) {
                System.out.println("Invalid input");
                scanner.next();
                continue;
            }
            return scanner.next();
        }
    }
}
