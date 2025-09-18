//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Input input = new Input();
        Palindrome pal = new Palindrome();

        String word = input.word();
        if (pal.checker(word)) {
            System.out.println("It's a palindrome");
        }
        else {
            System.out.println("It's not a palindrome");
        }
    }
}