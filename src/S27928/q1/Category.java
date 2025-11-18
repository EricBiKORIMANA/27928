package S27928.q1;

import java.time.LocalDate;

public class Category extends Warehouse{
    private String categoryName;
    private String categoryCode;



    public Category(int id, LocalDate createdDate, LocalDate updatedDate, String warehouseName, String location,
                    String contactNumber, String categoryName, String categoryCode) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber);
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        if (!categoryName.matches("^[a-zA-Z0-9]+$")) {
            System.out.println("Category name must be alphanumeric.");
            
        } else {
            this.categoryName = categoryName;
            return;
        }
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        if (categoryCode.length() != 3) {
            System.out.println("Category code must be 3 characters long.");
        } else {
            this.categoryCode = categoryCode;
            return;
        }
        
    }



}
