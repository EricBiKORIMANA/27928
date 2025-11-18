package S27928.q1;

import java.time.LocalDate;

public class StockReport extends Inventory{
    private LocalDate reportDate;
    private String remarks;

    public StockReport(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location,
                       String contactNumber, String categoryName, String categoryCode, String supplierName, String supplierEmail,
                       String supplierPhone, String productName, double unitPrice, int stockLimit, int quantityAvailable,
                       int reorderLevel, LocalDate purchaseDate, int purchaseQuantity, String supplierName2, LocalDate saleDate,
                       int soldQuantity, String customerName, int totalItems, double stockValue, LocalDate reportDate,
                       String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable,
                reorderLevel, purchaseDate, purchaseQuantity, supplierName2, saleDate, soldQuantity, customerName,
                totalItems, stockValue);
        this.reportDate = reportDate;
        this.remarks = remarks;
    }



    public LocalDate getReportDate() {
        return reportDate;
    }



    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }



    public String getRemarks() {
        return remarks;
    }


    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }


    public void generateReport(){
        System.out.println("\n===== STOCK REPORT =====");
        System.out.println("STUDENT ID: 27928");
        System.out.println("Warehouse: " + getWarehouseName());
        System.out.println("Category: " + getCategoryName());
        System.out.println("Supplier: " + getSupplierName());
        System.out.println("Product: " + getProductName());
        System.out.println("Unit Price: " + getUnitPrice());
        System.out.println("Quantity Available: " + getQuantityAvailable());
        System.out.println("Total Items in Inventory: " + getTotalItems());
        System.out.println("Stock Value: " + getStockValue());
        System.out.println("========================\n");
    }



}

