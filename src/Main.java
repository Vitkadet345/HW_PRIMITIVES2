public class Main {
    public static void main(String[] args) {
        int amount = 300;
        int addition = 1000;

        int total;

        if (addition < 1000) {
            total = amount + addition;
        } else {
            total = addition / 100 + addition + amount;
        }

        System.out.println("Сумма пополнения = " + total);

    }
}