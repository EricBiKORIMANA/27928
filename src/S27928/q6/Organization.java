package S27928.q6;

import java.time.LocalDate;

public class Organization extends Entity{
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organization(int id, LocalDate createdDate, LocalDate updatedDate,
                        String orgName, String orgCode, String rssbNumber, String contactEmail) {
        super(id, createdDate, updatedDate);
        if (!rssbNumber.matches("\\d{8}"))
            throw new IllegalArgumentException("RSSB number must be 8 digits");
        if (!contactEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
            throw new IllegalArgumentException("Invalid email format");
        if (orgCode.length() < 3)
            throw new IllegalArgumentException("Organization code must have >= 3 chars");
        this.orgName = orgName;
        this.orgCode = orgCode;
        this.rssbNumber = rssbNumber;
        this.contactEmail = contactEmail;
    }

    public String getOrgName() {
        return orgName;
    }

    public String getOrgCode() {
        return orgCode;
    }

    public String getRssbNumber() {
        return rssbNumber;
    }

    public String getContactEmail() {
        return contactEmail;
    }
}