//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int account = 300;
        int amount = 1300;
        boolean thousand = amount > 1000;

        int bonus;
        if (thousand) {
            bonus = amount / 100;
        } else {
            bonus = 0;
        }

        System.out.println("Ваш баланс: " + (amount + account + bonus));

        System.out.println("Бонусных рублей на вашем счету: " + bonus);
    }
}