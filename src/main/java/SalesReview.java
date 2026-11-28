import java.util.List;
import java.util.Locale;

public class SalesReview {

    private static final int VOLUME_DISCOUNT_MIN_UNITS = 10;
    private static final double VOLUME_DISCOUNT_FACTOR = 0.90;
    private static final double VIP_DISCOUNT_FACTOR = 0.95;

    public static class Sale {
        private final String productName;
        private final double unitPrice;
        private final int quantity;

        public Sale(String productName, double unitPrice, int quantity) {
            if (productName == null || productName.isBlank()) {
                throw new IllegalArgumentException("Product name must not be blank");
            }
            if (unitPrice < 0 || quantity < 0) {
                throw new IllegalArgumentException("Price and quantity must be non-negative");
            }
            this.productName = productName;
            this.unitPrice = unitPrice;
            this.quantity = quantity;
        }

        public String getProductName() {
            return productName;
        }

        public double getUnitPrice() {
            return unitPrice;
        }

        public int getQuantity() {
            return quantity;
        }

        public double subtotal() {
            return unitPrice * quantity;
        }
    }

    private static double sumSubtotals(List<Sale> sales) {
        double subtotalSum = 0.0;
        for (Sale sale : sales) {
            subtotalSum += sale.subtotal();
        }
        return subtotalSum;
    }

    private static int sumUnits(List<Sale> sales) {
        int totalUnits = 0;
        for (Sale sale : sales) {
            totalUnits += sale.getQuantity();
        }
        return totalUnits;
    }

    private static double applyDiscounts(double amount, int totalUnits, boolean isVip) {
        double discountedAmount = amount;
        if (totalUnits >= VOLUME_DISCOUNT_MIN_UNITS) {
            discountedAmount *= VOLUME_DISCOUNT_FACTOR;
        }
        if (isVip) {
            discountedAmount *= VIP_DISCOUNT_FACTOR;
        }
        return discountedAmount;
    }

    public double calculateTotal(List<Sale> sales, boolean isVip) {
        return applyDiscounts(sumSubtotals(sales), sumUnits(sales), isVip);
    }

    public void printSummary(List<Sale> sales, boolean isVip) {
        double subtotal = sumSubtotals(sales);
        double total = calculateTotal(sales, isVip);

        for (Sale sale : sales) {
            System.out.println(
                sale.getProductName() + ": " + sale.subtotal()
            );
        }

        System.out.printf(
            Locale.US, "Subtotal: %.2f%n", subtotal
        );

        System.out.printf(
            Locale.US, "Total: %.2f%n", total
        );
    }

    public static void main(String[] args) {
        SalesReview salesReview = new SalesReview();

        List<Sale> sales = List.of(
            new Sale("Mouse", 20, 3),
            new Sale("Keyboard", 50, 7)
        );

        salesReview.printSummary(sales, true);
    }
}