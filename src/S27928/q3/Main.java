package S27928.q3;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ID: 27928 ");

        try {
            System.out.println("=== TAX ADMINISTRATION SYSTEM ===\n");

            System.out.print("Enter Record ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Tax Authority Name: ");
            String authorityName = sc.nextLine();
            System.out.print("Enter Region: ");
            String region = sc.nextLine();
            System.out.print("Enter Authority Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Tax Category Name: ");
            String categoryName = sc.nextLine();
            System.out.print("Enter Tax Rate (e.g., 0.15 for 15%): ");
            double rate = sc.nextDouble();
            sc.nextLine();
            System.out.print("Enter Category Code (>= 3 chars): ");
            String code = sc.nextLine();

            System.out.print("Enter Taxpayer TIN (9 digits): ");
            String tin = sc.nextLine();
            System.out.print("Enter Taxpayer Name: ");
            String taxpayerName = sc.nextLine();
            System.out.print("Enter Taxpayer Address: ");
            String address = sc.nextLine();

            System.out.print("Enter Employer Name: ");
            String employerName = sc.nextLine();
            System.out.print("Enter Employer TIN (9 digits): ");
            String employerTIN = sc.nextLine();
            System.out.print("Enter Employer Contact (10 digits): ");
            String contact = sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String employeeName = sc.nextLine();
            System.out.print("Enter Employee Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();
            System.out.print("Enter Employee TIN (9 digits): ");
            String employeeTIN = sc.nextLine();

            System.out.print("Enter Declaration Month: ");
            String declarationMonth = sc.nextLine();
            System.out.print("Enter Total Income: ");
            double totalIncome = sc.nextDouble();

            System.out.print("Enter Assessed Tax: ");
            double assessedTax = sc.nextDouble();

            System.out.print("Enter Payment Amount: ");
            double paymentAmount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Receipt Number: ");
            String receiptNo = sc.nextLine();
            System.out.print("Enter Total Tax: ");
            double totalTax = sc.nextDouble();
            System.out.print("Enter Tax Credits: ");
            double credits = sc.nextDouble();

            LocalDate today = LocalDate.now();

            TaxRecord record = new TaxRecord(
                    id, today, today, authorityName, region, email,
                    categoryName, rate, code, tin, taxpayerName, address,
                    employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                    declarationMonth, totalIncome, today, assessedTax,
                    today, paymentAmount, receiptNo, totalTax, credits
            );

            record.displayTaxRecord();

        } catch (TaxDataException e) {
            System.out.println("Tax Data Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}

