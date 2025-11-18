package S27928.q1;

import java.time.LocalDate;

public class Sale extends Purchase{
    private  LocalDate saleDate;
    private int soldQuantity;
    private String customerName;

    public Sale(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location,
                String contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail,
                String supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable,
                int reorderLevel, LocalDate purchaseDate, int purchaseQuantity, String supplierName2, LocalDate saleDate,
                int soldQuantity, String customerName) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable,
                reorderLevel, purchaseDate, purchaseQuantity, supplierName2);
        this.saleDate = saleDate;
        this.soldQuantity = soldQuantity;
        this.customerName = customerName;
    }

    public LocalDate getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDate saleDate) {
        if (saleDate == null) {
            System.out.println("saleDate is null");
        } else {
            this.saleDate = saleDate;
            return;
        }
    }

    public int getSoldQuantity() {
        return soldQuantity;
    }

    public void setSoldQuantity(int soldQuantity) {
        if (soldQuantity < 0) {
            System.out.println("Sold Quantity is negative");
        } else {
            this.soldQuantity = soldQuantity;
            return;
        }
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }





}

