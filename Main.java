import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        int a = scanner.nextInt();
        System.out.println(isEven(a));
    }
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }
}