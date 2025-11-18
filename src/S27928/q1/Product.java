package S27928.q1;

import java.time.LocalDate;

public class Product extends Supplier{
    private String productName;
    private double UnitPrice;
    private int stockLimit;


    public Product(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location,
                   String contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail,
                   String supplierPhone, String productName, double unitPrice, int stockLimit) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone);
        this.productName = productName;
        UnitPrice = unitPrice;
        this.stockLimit = stockLimit;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getUnitPrice() {
        return UnitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice < 0) {
            System.out.println("Unit price cannot be negative.");
        } else {
            UnitPrice = unitPrice;
            return;
        }
    }

    public int getStockLimit() {
        return stockLimit;
    }

    public void setStockLimit(int stockLimit) {
        if (stockLimit <= 0) {
            System.out.println("Stock limit cannot be negative.");
        } else{
            this.stockLimit = stockLimit;
            return;
        }
    }



}