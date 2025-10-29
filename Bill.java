public class Bill {
    private double totalPrice;
    private int itemCount;

    public void addItem(double price) {
        totalPrice += price;
        itemCount++;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public double getDiscount() {
        if (totalPrice >= 10000) return totalPrice * 0.40;
        else if (totalPrice >= 6000) return totalPrice * 0.30;
        else if (totalPrice >= 3000) return totalPrice * 0.18;
        else if (totalPrice >= 1) return totalPrice * 0.08;
        else return 0;
    }

    public double getFinalAmount() {
        return totalPrice - getDiscount();
    }

    public void printBill() {
        System.out.println("\n=== Final Bill ===");
        System.out.println("Total Items: " + itemCount);
        System.out.printf("Total Price: ₹%.2f\n", totalPrice);
        System.out.printf("Discount: ₹%.2f\n", getDiscount());
        System.out.printf("Amount to Pay: ₹%.2f\n", getFinalAmount());
    }
}

