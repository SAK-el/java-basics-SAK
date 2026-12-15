import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       int sum =0;
       while (true) {
           System.out.println("Введите число");
           int i = scanner.nextInt();
           if (i==0) {
               break;
           }
           sum = i + sum;
       }
       System.out.println("Сумма:" +sum);
    }
}