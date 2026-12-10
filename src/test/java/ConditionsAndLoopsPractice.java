public class ConditionsAndLoopsPractice {
    public static void main(String[] args) {
        double[] cartPrices = {450.0, 1200.0, 3500.0, 800.0, 2100.0};
        double totalSum = 0;
        for (double cartPrice : cartPrices) {
            totalSum = totalSum + cartPrice;
        }
        if (totalSum >= 5000.00) {
            System.out.println("Доставка бесплатная! Итого к оплате: " + totalSum);
        } else {
            totalSum += 500;
            System.out.println("Доставка платная (+500). Итого к оплате: " + totalSum);
        }
    }
}
