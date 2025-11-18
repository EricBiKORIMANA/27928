package S27928.q1;

import java.time.LocalDate;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ID: 27928 ");

        try {
            System.out.println("=== STOCK MANAGEMENT SYSTEM ===\n");

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Warehouse Name: ");
            String warehouseName = sc.nextLine();
            System.out.print("Enter Location: ");
            String location = sc.nextLine();
            System.out.print("Enter Contact Number (10 digits): ");
            String contactNumber = sc.nextLine();

            System.out.print("Enter Category Name: ");
            String categoryName = sc.nextLine();
            System.out.print("Enter Category Code (alphanumeric, >= 3 chars): ");
            String categoryCode = sc.nextLine();

            System.out.print("Enter Supplier Name: ");
            String supplierName = sc.nextLine();
            System.out.print("Enter Supplier Email: ");
            String supplierEmail = sc.nextLine();
            System.out.print("Enter Supplier Phone (10 digits): ");
            String supplierPhone = sc.nextLine();

            System.out.print("Enter Product Name: ");
            String productName = sc.nextLine();
            System.out.print("Enter Unit Price: ");
            double unitPrice = sc.nextDouble();
            System.out.print("Enter Stock Limit: ");
            int stockLimit = sc.nextInt();

            System.out.print("Enter Quantity Available: ");
            int quantityAvailable = sc.nextInt();
            System.out.print("Enter Reorder Level: ");
            int reorderLevel = sc.nextInt();

            System.out.print("Enter Purchased Quantity: ");
            int purchasedQuantity = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Purchase Supplier Name: ");
            String purchaseSupplierName = sc.nextLine();

            System.out.print("Enter Sold Quantity: ");
            int soldQuantity = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Customer Name: ");
            String customerName = sc.nextLine();

            System.out.print("Enter Total Items in Inventory: ");
            int totalItems = sc.nextInt();
            System.out.print("Enter Stock Value: ");
            double stockValue = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Report Remarks: ");
            String remarks = sc.nextLine();

            LocalDate today = LocalDate.now();

            StockReport report = new StockReport(
                    id, today, today, warehouseName, location, contactNumber,
                    categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                    productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                    today, purchasedQuantity, purchaseSupplierName,
                    today, soldQuantity, customerName, totalItems, stockValue,
                    today, remarks);

            report.generateReport();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}