package S27928.q4;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ID: 27928 ");

        try {
            System.out.println("=== PROCUREMENT MANAGEMENT SYSTEM ===\n");

            System.out.print("Enter Record ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Organization Name: ");
            String orgName = sc.nextLine();
            System.out.print("Enter Address: ");
            String address = sc.nextLine();
            System.out.print("Enter Contact Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Department Name: ");
            String deptName = sc.nextLine();
            System.out.print("Enter Department Code (>= 3 chars): ");
            String deptCode = sc.nextLine();

            System.out.print("Enter Supplier Name: ");
            String supplierName = sc.nextLine();
            System.out.print("Enter Supplier TIN (9 digits): ");
            String tin = sc.nextLine();
            System.out.print("Enter Supplier Contact (10 digits): ");
            String contact = sc.nextLine();

            System.out.print("Enter Product Name: ");
            String productName = sc.nextLine();
            System.out.print("Enter Unit Price: ");
            double unitPrice = sc.nextDouble();
            System.out.print("Enter Quantity: ");
            int quantity = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter PO Number: ");
            String poNumber = sc.nextLine();
            System.out.print("Enter Total Amount: ");
            double totalAmount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Delivered By: ");
            String deliveredBy = sc.nextLine();

            System.out.print("Enter Inspector Name: ");
            String inspector = sc.nextLine();
            System.out.print("Enter Inspection Status (Passed/Failed): ");
            String status = sc.nextLine();
            System.out.print("Enter Inspection Remarks: ");
            String remarks = sc.nextLine();

            System.out.print("Enter Invoice Number: ");
            String invoiceNo = sc.nextLine();
            System.out.print("Enter Invoice Amount: ");
            double invoiceAmount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Report Summary: ");
            String summary = sc.nextLine();

            System.out.print("How many invoices to include in total calculation? ");
            int numInvoices = sc.nextInt();
            List<Double> invoices = new ArrayList<>();
            for (int i = 0; i < numInvoices; i++) {
                System.out.print("Enter invoice " + (i + 1) + " amount: ");
                invoices.add(sc.nextDouble());
            }

            LocalDate today = LocalDate.now();

            ProcurementReport report = new ProcurementReport(
                    id, today, today, orgName, address, email, deptName, deptCode,
                    supplierName, tin, contact, productName, unitPrice, quantity,
                    poNumber, today, totalAmount, today, deliveredBy,
                    inspector, status, remarks, invoiceNo, invoiceAmount,
                    today, summary, invoices);

            report.displayReport();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}