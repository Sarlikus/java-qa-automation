import org.openqa.selenium.devtools.v127.audits.model.BounceTrackingIssueDetails;

public class VariablePractice {
    public static void main(String[] args) {
        String productName = "смартфон";
        double price = 1.3;
        int quantity = 3;
        boolean hasDiscount = false;
        double totalPrice = price * quantity;
        System.out.println("Товар: " + productName);
        System.out.println("Итоговая сумма: " + totalPrice);
        System.out.println("Есть скидка: " + hasDiscount);
    }


}


