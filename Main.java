public class Main {
    public static void main(String[] args) {
        try {
            int x = Integer.parseInt("abs");
            System.out.println(x);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: превратить текст в число нельзя");
        }
        System.out.println("Дальше");
    }
}