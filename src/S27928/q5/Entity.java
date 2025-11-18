package S27928.q5;

import java.time.LocalDate;
import java.util.Scanner;

public class Entity {
    private int id;
    private LocalDate createdDate;
    private LocalDate updatedDate;

    public Entity(int id, LocalDate createdDate, LocalDate updatedDate) {
        if (id <= 0)
            throw new IllegalArgumentException("Validation Error: ID must be greater than 0");
        if (createdDate == null)
            throw new IllegalArgumentException("Validation Error: Created date cannot be null");
        if (updatedDate == null)
            throw new IllegalArgumentException("Validation Error: Updated date cannot be null");
        if (updatedDate.isBefore(createdDate))
            throw new IllegalArgumentException(" Validation Error: Updated date cannot be before created date");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() {
        return id;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public LocalDate getUpdatedDate() {
        return updatedDate;
    }
}
