public class MethodsPractice {
    public static void main(String[] args) {
        double[] orderPrices = {1200.0, 2500.0, 800.0};
        double sum = calculateOrderTotal(orderPrices);
        printOrderReceipt("Александр", sum);
    }

    public static double calculateOrderTotal(double[] orderPrices) {
        double totalSum = 0.0;
        for (double price : orderPrices) {
            totalSum += price;
        }
        return totalSum;
    }

    public static void printOrderReceipt(String customerName, double totalAmount) {
        System.out.println("Клиент: " + customerName + " | К оплате: " + totalAmount);
    }

}
