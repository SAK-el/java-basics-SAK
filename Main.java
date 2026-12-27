import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("exit")) {
                break;
            }
            try {
                String[] parts = input.split(" ");
                if (parts.length != 3) {
                    System.out.println("Неверный формат. Пишите по формуле: число оператор число");
                    continue;
                }
                int a = Integer.parseInt(parts[0]);
                int b = Integer.parseInt(parts[2]);
                if (parts[1].equals("+")) {
                    System.out.println(a + b);
                } else if (parts[1].equals("-")) {
                    System.out.println(a - b);
                } else if (parts[1].equals("/")) {
                    if (b == 0) {
                        System.out.println("Ошибка: на ноль делить нельзя");
                    } else {
                        System.out.println(a / b);
                    }
                } else if (parts[1].equals("*")) {
                    System.out.println(a * b);
                } else {
                    System.out.println("Ошибка: неизвестный оператор");
                }
            } catch (NumberFormatException e){
                System.out.println("Ошибка: превратить текст в число нельзя");
            }
        } System.out.println("Программа завершена");
    }
}