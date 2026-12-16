import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        String original = scanner.nextLine();
        String trimmed =original.trim();
        System.out.println("До: "+original.length());
        System.out.println("После: "+trimmed.length());
    }
}