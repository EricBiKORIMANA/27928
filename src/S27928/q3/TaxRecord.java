package S27928.q3;

import java.time.LocalDate;
import java.time.Month;

public class TaxRecord extends Payment{
    private String receiptNo;
    private double totalTax;
    private double credits;

    public TaxRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                     String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     LocalDate assessmentDate, double assessedTax,
                     LocalDate paymentDate, double paymentAmount,
                     String receiptNo, double totalTax, double credits) throws TaxDataException {
        super(id, createdDate, updatedDate, authorityName, region, email,
              categoryName, rate, code, tin, taxpayerName, address,
              employerName, employerTIN, contact, employeeName, salary, employeeTIN,
              declarationMonth, totalIncome, assessmentDate, assessedTax,
              paymentDate, paymentAmount);
        this.receiptNo = receiptNo;
        this.totalTax = totalTax;
        this.credits = credits;
    }

    public double computeTax() {
        return (getSalary() * getRate()) - credits;
    }

    public void displayTaxRecord() {
        System.out.println("\n========== TAX RECORD ==========");
        System.out.println("Receipt Number: " + receiptNo);
        System.out.println("Record ID: " + getId());
        System.out.println("\n--- Tax Authority Information ---");
        System.out.println("Authority: " + getAuthorityName());
        System.out.println("Region: " + getRegion());
        System.out.println("Email: " + getEmail());
        System.out.println("\n--- Tax Category ---");
        System.out.println("Category: " + getCategoryName());
        System.out.println("Tax Rate: " + (getRate() * 100) + "%");
        System.out.println("Code: " + getCode());
        System.out.println("\n--- Taxpayer Information ---");
        System.out.println("TIN: " + getTin());
        System.out.println("Name: " + getTaxpayerName());
        System.out.println("Address: " + getAddress());
        System.out.println("\n--- Employer Information ---");
        System.out.println("Employer: " + getEmployerName());
        System.out.println("Employer TIN: " + getEmployerTIN());
        System.out.println("Contact: " + getContact());
        System.out.println("\n--- Employee Information ---");
        System.out.println("Employee: " + getEmployeeName());
        System.out.println("Employee TIN: " + getEmployeeTIN());
        System.out.println("Salary: RWF " + String.format("%.2f", getSalary()));
        System.out.println("\n--- Tax Declaration ---");
        System.out.println("Declaration Month: " + getDeclarationMonth());
        System.out.println("Total Income: RWF " + String.format("%.2f", getTotalIncome()));
        System.out.println("\n--- Tax Assessment ---");
        System.out.println("Assessment Date: " + getAssessmentDate());
        System.out.println("Assessed Tax: RWF " + String.format("%.2f", getAssessedTax()));
        System.out.println("\n--- Payment Information ---");
        System.out.println("Payment Date: " + getPaymentDate());
        System.out.println("Payment Amount: RWF " + String.format("%.2f", getPaymentAmount()));
        System.out.println("\n--- Tax Computation ---");
        System.out.println("Total Tax: RWF " + String.format("%.2f", totalTax));
        System.out.println("Credits: RWF " + String.format("%.2f", credits));
        System.out.println("Computed Tax (Salary × Rate - Credits): RWF " + String.format("%.2f", computeTax()));
        System.out.println("================================\n");
    }
}
    

