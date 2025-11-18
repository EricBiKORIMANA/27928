package S27928.q6;

import java.time.LocalDate;

public class Payslip extends Payroll{
    private String payslipNumber;
    private LocalDate issueDate;

    public Payslip(int id, LocalDate createdDate, LocalDate updatedDate,
            String orgName, String orgCode, String rssbNumber, String contactEmail,
            String deptName, String deptCode, String managerName,
            int employeeID, String fullName, String position,
            double baseSalary, boolean rssbRegistered,
            int month, int year, LocalDate startDate, LocalDate endDate,
            double basicPay, double transportAllowance, double housingAllowance,
            double rssbContribution, double payeTax, double loanDeduction,
            double overtimeHours, double overtimeRate, double bonus,
            double grossSalary, double totalDeductions, double netSalary,
            String payslipNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position,
                baseSalary, rssbRegistered, month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus,
                grossSalary, totalDeductions, netSalary);
        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }

    public void generatePayslip() {
        double computedGross = getBasicPay() + getTransportAllowance() + getHousingAllowance()
                + (getOvertimeHours() * getOvertimeRate()) + getBonus();
        double computedDeductions = getRssbContribution() + getPayeTax() + getLoanDeduction();
        double computedNet = computedGross - computedDeductions;

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              PAYROLL PAYSLIP (RSSB REGISTERED)            ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\nPayslip Number: " + payslipNumber);
        System.out.println("Issue Date: " + issueDate);
        System.out.println("\n────────────────────────────────────────────────────────────");
        System.out.println("                  ORGANIZATION INFORMATION");
        System.out.println("────────────────────────────────────────────────────────────");
        System.out.println("Organization: " + getOrgName());
        System.out.println("Org Code: " + getOrgCode());
        System.out.println("RSSB Number: " + getRssbNumber());
        System.out.println("Email: " + getContactEmail());
        System.out.println("\n────────────────────────────────────────────────────────────");
        System.out.println("                  DEPARTMENT INFORMATION");
        System.out.println("────────────────────────────────────────────────────────────");
        System.out.println("Department: " + getDeptName());
        System.out.println("Dept Code: " + getDeptCode());
        System.out.println("Manager: " + getManagerName());
        System.out.println("\n────────────────────────────────────────────────────────────");
        System.out.println("                   EMPLOYEE INFORMATION");
        System.out.println("────────────────────────────────────────────────────────────");
        System.out.println("Employee ID: " + getEmployeeID());
        System.out.println("Full Name: " + getFullName());
        System.out.println("Position: " + getPosition());
        System.out.println("Base Salary: RWF " + String.format("%,.2f", getBaseSalary()));
        System.out.println("RSSB Registered: " + (isRssbRegistered() ? "Yes" : "No"));
        System.out.println("\n────────────────────────────────────────────────────────────");
        System.out.println("                    PAYROLL PERIOD");
        System.out.println("────────────────────────────────────────────────────────────");
        System.out.println("Month/Year: " + getMonth() + "/" + getYear());
        System.out.println("Period: " + getStartDate() + " to " + getEndDate());
        System.out.println("\n────────────────────────────────────────────────────────────");
        System.out.println("                    SALARY STRUCTURE");
        System.out.println("────────────────────────────────────────────────────────────");
        System.out.println("Basic Pay:              RWF " + String.format("%,10.2f", getBasicPay()));
        System.out.println("Transport Allowance:    RWF " + String.format("%,10.2f", getTransportAllowance()));
        System.out.println("Housing Allowance:      RWF " + String.format("%,10.2f", getHousingAllowance()));
        System.out.println("Overtime (" + getOvertimeHours() + " hrs @ " + getOvertimeRate() + "): RWF "
                + String.format("%,10.2f", getOvertimeHours() * getOvertimeRate()));
        System.out.println("Bonus:                  RWF " + String.format("%,10.2f", getBonus()));
        System.out.println("                        ─────────────────");
        System.out.println("Gross Salary:           RWF " + String.format("%,10.2f", computedGross));
        System.out.println("\n────────────────────────────────────────────────────────────");
        System.out.println("                       DEDUCTIONS");
        System.out.println("────────────────────────────────────────────────────────────");
        System.out.println("RSSB Contribution (5%): RWF " + String.format("%,10.2f", getRssbContribution()));
        System.out.println("PAYE Tax:               RWF " + String.format("%,10.2f", getPayeTax()));
        System.out.println("Loan Deduction:         RWF " + String.format("%,10.2f", getLoanDeduction()));
        System.out.println("                        ─────────────────");
        System.out.println("Total Deductions:       RWF " + String.format("%,10.2f", computedDeductions));
        System.out.println("\n════════════════════════════════════════════════════════════");
        System.out.println("NET SALARY:             RWF " + String.format("%,10.2f", computedNet));
        System.out.println("════════════════════════════════════════════════════════════\n");
    }
}
