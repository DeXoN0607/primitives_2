
public class Main {
    public static void main(String[] args) {

        int balance = 113;
        int replenishment = 999;
        int bonusAmount = 0;

        if (replenishment > 1000) {
            bonusAmount = replenishment / 100;
            replenishment = replenishment + bonusAmount;
        }
        int newBalance = balance + replenishment;

        System.out.println("Ваш баланс:" + newBalance);
        System.out.println("Бонусных рублей начислено:" + bonusAmount);
    }
}