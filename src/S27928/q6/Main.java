package S27928.q6;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ID: 27928 ");

        try {
            System.out.println("═══════════════════════════════════════════════════");
            System.out.println("   PAYROLL MANAGEMENT SYSTEM (RSSB INTEGRATED)");
            System.out.println("═══════════════════════════════════════════════════\n");

            System.out.print("Enter Payslip ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("\n--- Organization Details ---");
            System.out.print("Organization Name: ");
            String orgName = sc.nextLine();
            System.out.print("Organization Code (>= 3 chars): ");
            String orgCode = sc.nextLine();
            System.out.print("RSSB Number (8 digits): ");
            String rssbNumber = sc.nextLine();
            System.out.print("Contact Email: ");
            String email = sc.nextLine();

            System.out.println("\n--- Department Details ---");
            System.out.print("Department Name: ");
            String deptName = sc.nextLine();
            System.out.print("Department Code (>= 3 chars): ");
            String deptCode = sc.nextLine();
            System.out.print("Manager Name: ");
            String manager = sc.nextLine();

            System.out.println("\n--- Employee Details ---");
            System.out.print("Employee ID (>= 1000): ");
            int empID = sc.nextInt();
            sc.nextLine();
            System.out.print("Full Name: ");
            String fullName = sc.nextLine();
            System.out.print("Position: ");
            String position = sc.nextLine();
            System.out.print("Base Salary: ");
            double baseSalary = sc.nextDouble();
            System.out.print("RSSB Registered (true/false): ");
            boolean rssbReg = sc.nextBoolean();

            System.out.println("\n--- Payroll Period ---");
            System.out.print("Month (1-12): ");
            int month = sc.nextInt();
            System.out.print("Year: ");
            int year = sc.nextInt();

            System.out.println("\n--- Salary Structure ---");
            System.out.print("Basic Pay: ");
            double basicPay = sc.nextDouble();
            System.out.print("Transport Allowance: ");
            double transport = sc.nextDouble();
            System.out.print("Housing Allowance: ");
            double housing = sc.nextDouble();

            System.out.println("\n--- Additional Allowances ---");
            System.out.print("Overtime Hours: ");
            double overtimeHrs = sc.nextDouble();
            System.out.print("Overtime Rate: ");
            double overtimeRate = sc.nextDouble();
            System.out.print("Bonus: ");
            double bonus = sc.nextDouble();

            System.out.println("\n--- Deductions ---");
            double rssbContribution = basicPay * 0.05; // Auto-calculate 5%
            System.out.println("RSSB Contribution (5% of basic): RWF " + rssbContribution);
            System.out.print("PAYE Tax: ");
            double paye = sc.nextDouble();
            System.out.print("Loan Deduction: ");
            double loan = sc.nextDouble();
            sc.nextLine();

            double grossSalary = basicPay + transport + housing + (overtimeHrs * overtimeRate) + bonus;
            double totalDeductions = rssbContribution + paye + loan;
            double netSalary = grossSalary - totalDeductions;

            System.out.print("\nEnter Payslip Number: ");
            String payslipNo = sc.nextLine();

            LocalDate today = LocalDate.now();
            LocalDate periodStart = LocalDate.of(year, month, 1);
            LocalDate periodEnd = periodStart.plusMonths(1).minusDays(1);

            Payslip payslip = new Payslip(
                    id, today, today, orgName, orgCode, rssbNumber, email,
                    deptName, deptCode, manager, empID, fullName, position, baseSalary, rssbReg,
                    month, year, periodStart, periodEnd, basicPay, transport, housing,
                    rssbContribution, paye, loan, overtimeHrs, overtimeRate, bonus,
                    grossSalary, totalDeductions, netSalary, payslipNo, today);

            payslip.generatePayslip();

        } catch (Exception e) {
            System.out.println("\n Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }
}