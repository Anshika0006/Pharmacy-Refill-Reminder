package pharmacyrefill;

import java.time.LocalDate;

public class Medicine {
    private String name;
    private int dailyQuantity;
    private int stock;
    private int refillLevel;

    public Medicine(String name, int dailyQuantity, int stock, int refillLevel) {
        this.name = name;
        this.dailyQuantity = dailyQuantity;
        this.stock = stock;
        this.refillLevel = refillLevel;
    }

    public String getName() {
        return name;
    }

    public int getDailyQuantity() {
        return dailyQuantity;
    }

    public int getStock() {
        return stock;
    }

    public int getRefillLevel() {
        return refillLevel;
    }

    public int getDaysLeft() {
        if (dailyQuantity <= 0) {
            return 0;
        }
        return stock / dailyQuantity;
    }

    public LocalDate getExpectedRefillDate() {
        return LocalDate.now().plusDays(getDaysLeft());
    }

    public boolean needsRefill() {
        return stock <= refillLevel;
    }

    public void addStock(int quantity) {
        if (quantity > 0) {
            stock = stock + quantity;
        }
    }

    public void display() {
        System.out.println("Medicine: " + name);
        System.out.println("Daily quantity: " + dailyQuantity);
        System.out.println("Available stock: " + stock);
        System.out.println("Expected refill date: " + getExpectedRefillDate());
        System.out.println("Refill reminder: " + (needsRefill() ? "Yes" : "No"));
        System.out.println("--------------------------------");
    }
}
