package S27928.q4;

import java.time.LocalDate;
import java.util.List;

public class ProcurementReport extends Invoice{
    private LocalDate reportDate;
    private String summary;
    private List<Double> allInvoiceAmounts;

    public ProcurementReport(int id, LocalDate createdDate, LocalDate updatedDate,
            String orgName, String address, String contactEmail,
            String deptName, String deptCode,
            String supplierName, String supplierTIN, String contact,
            String productName, double unitPrice, int quantity,
            String poNumber, LocalDate orderDate, double totalAmount,
            LocalDate deliveryDate, String deliveredBy,
            String inspectorName, String status, String remarks,
            String invoiceNo, double invoiceAmount,
            LocalDate reportDate, String summary, List<Double> allInvoiceAmounts) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity, poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy, inspectorName, status, remarks,
                invoiceNo, invoiceAmount);
        this.reportDate = reportDate;
        this.summary = summary;
        this.allInvoiceAmounts = allInvoiceAmounts;
    }

    public double calculateTotal() {
        double total = 0;
        for (double amount : allInvoiceAmounts) {
            total += amount;
        }
        return total;
    }

    public void displayReport() {
        System.out.println("\n========== PROCUREMENT REPORT ==========");
        System.out.println("Report Date: " + reportDate);
        System.out.println("Report ID: " + getId());
        System.out.println("\n--- Organization Information ---");
        System.out.println("Organization: " + getOrgName());
        System.out.println("Address: " + getAddress());
        System.out.println("Email: " + getContactEmail());
        System.out.println("\n--- Department Information ---");
        System.out.println("Department: " + getDeptName());
        System.out.println("Code: " + getDeptCode());
        System.out.println("\n--- Supplier Information ---");
        System.out.println("Supplier: " + getSupplierName());
        System.out.println("TIN: " + getSupplierTIN());
        System.out.println("Contact: " + getContact());
        System.out.println("\n--- Product Information ---");
        System.out.println("Product: " + getProductName());
        System.out.println("Unit Price: RWF " + getUnitPrice());
        System.out.println("Quantity: " + getQuantity());
        System.out.println("\n--- Purchase Order ---");
        System.out.println("PO Number: " + getPoNumber());
        System.out.println("Order Date: " + getOrderDate());
        System.out.println("Total Amount: RWF " + getTotalAmount());
        System.out.println("\n--- Delivery Information ---");
        System.out.println("Delivery Date: " + getDeliveryDate());
        System.out.println("Delivered By: " + getDeliveredBy());
        System.out.println("\n--- Inspection Details ---");
        System.out.println("Inspector: " + getInspectorName());
        System.out.println("Status: " + getStatus());
        System.out.println("Remarks: " + getRemarks());
        System.out.println("\n--- Invoice Information ---");
        System.out.println("Invoice Number: " + getInvoiceNo());
        System.out.println("Invoice Amount: RWF " + getInvoiceAmount());
        System.out.println("\n--- Summary ---");
        System.out.println("Summary: " + summary);
        System.out.println("Total of All Invoices: RWF " + String.format("%.2f", calculateTotal()));
        System.out.println("========================================\n");
    }
}