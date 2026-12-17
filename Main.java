import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        String[] parts = input.split(" ");
        try {
            int a = Integer.parseInt(parts[0]);
            int b = Integer.parseInt(parts[2]);
            System.out.println(a + b);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: превратить текст в число нельзя");
        }
        System.out.println("Дальше");
    }
}