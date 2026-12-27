import java.util.Scanner;
public class Main {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
            while (true) {
                String input = scanner.nextLine();
                if(input.equals("exit")) {
                    break;
                }
                String[] parts = input.split(" ");
                int a = Integer.parseInt(parts[0]);
                int b = Integer.parseInt(parts[2]);
                if (parts[1].equals("+")) {
                    System.out.println(a + b);
                } else if (parts[1].equals("-")) {
                    System.out.println(a - b);
                } else if (parts[1].equals("/")) {
                    System.out.println(a / b);
                } else if (parts[1].equals("*")) {
                    System.out.println(a * b);
                } else {
                    System.out.println("Ошибка: неизвестный оператор");
                }
            }
            System.out.println("Программа завершена");
    }
}