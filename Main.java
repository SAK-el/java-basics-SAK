import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       while (true) {
           System.out.println("Введите текст");
           String input = scanner.nextLine();

           if(input.equals("стоп")) {
               break;
           }
           System.out.println("Вы ввели: "+ input);
       }
       System.out.println("Программа завершена");
    }
}