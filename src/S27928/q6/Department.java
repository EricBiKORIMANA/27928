package S27928.q6;


import java.time.LocalDate;

public class Department extends Organization{
    private String deptName;
    private String deptCode;
    private String managerName;

    public Department(int id, LocalDate createdDate, LocalDate updatedDate,
                      String orgName, String orgCode, String rssbNumber, String contactEmail,
                      String deptName, String deptCode, String managerName) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail);
        if (deptCode.length() < 3)
            throw new IllegalArgumentException("Department code must have >= 3 chars");
        if (deptName.isEmpty() || managerName.isEmpty())
            throw new IllegalArgumentException("Names cannot be empty");
        this.deptName = deptName;
        this.deptCode = deptCode;
        this.managerName = managerName;
    }

    public String getDeptName() {
        return deptName;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public String getManagerName() {
        return managerName;
    }


    
}
