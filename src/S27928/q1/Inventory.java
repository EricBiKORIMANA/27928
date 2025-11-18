package S27928.q1;

import java.time.LocalDate;

public class Inventory extends Sale{
    private int totalItems;
    private double StockValue;

    public Inventory(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location,
                     String contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail,
                     String supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable,
                     int reorderLevel, LocalDate purchaseDate, int purchaseQuantity, String supplierName2, LocalDate saleDate,
                     int soldQuantity, String customerName, int totalItems, double stockValue) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable,
                reorderLevel, purchaseDate, purchaseQuantity, supplierName2, saleDate, soldQuantity, customerName);
        this.totalItems = totalItems;
        StockValue = stockValue;
    }

    public int getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(int totalItems) {
        if (totalItems < 0) {
            System.out.println("Total items cannot be negative");
        } else {
            this.totalItems = totalItems;
        }
    }

    public double getStockValue() {
        return StockValue;
    }

    public void setStockValue(double stockValue) {
        StockValue = stockValue;
    }



}
