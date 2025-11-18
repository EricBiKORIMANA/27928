package S27928.q5;

import java.time.LocalDate;
import java.util.Scanner;

public class Department extends Institution{
    private String departmentName;
    private String departmentHead;

    public Department(int id, LocalDate createdDate, LocalDate updatedDate,
            String institutionName, String code, String address,
            String departmentName, String departmentHead) {
        super(id, createdDate, updatedDate, institutionName, code, address);
        if (departmentName.isEmpty() || departmentHead.isEmpty())
            throw new IllegalArgumentException("Department fields cannot be empty");
        this.departmentName = departmentName;
        this.departmentHead = departmentHead;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getDepartmentHead() {
        return departmentHead;
    }
}