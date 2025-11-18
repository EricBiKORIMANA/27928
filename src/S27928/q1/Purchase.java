package S27928.q1;

import java.time.LocalDate;

public class Purchase extends StockItem{
    private LocalDate purchaseDate;
    private int purchaseQuantity;
    private String supplierName;

    public Purchase(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location,
                    String contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail,
                    String supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable,
                    int reorderLevel, LocalDate purchaseDate, int purchaseQuantity, String supplierName2) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable,
                reorderLevel);
        this.purchaseDate = purchaseDate;
        this.purchaseQuantity = purchaseQuantity;
        supplierName = supplierName2;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public int getPurchaseQuantity() {
        return purchaseQuantity;
    }

    public void setPurchaseQuantity(int purchaseQuantity) {
        this.purchaseQuantity = purchaseQuantity;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }






}

