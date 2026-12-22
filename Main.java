import java.util.Scanner;
public class Main {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        if (a>= 18) {
            System.out.println("Можно: "+a);
        } else {
            System.out.println("Нельзя: "+a);
        }
    }
}