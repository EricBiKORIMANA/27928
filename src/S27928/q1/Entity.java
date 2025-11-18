package S27928.q1;

import java.time.LocalDate;
import java.util.Scanner;

public class Entity {
    private int id;
    private LocalDate createdDate;
    private LocalDate updatedDate;
    public Scanner sc = new Scanner(System.in);

    public Entity(int id, LocalDate createdDate, LocalDate updatedDate) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        do {
            if (id < 1) {
                System.out.println("ID must above Zero.");
                System.out.println("Please enter again:");
                id = sc.nextInt();
                this.id = id;

            } else {
                this.id = id;
                break;
            }
        } while (true);
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        if (createdDate == null) {
            System.out.println("Created date cannot be null");
            System.out.println("Please enter again: ");
            createdDate = LocalDate.parse(sc.nextLine());
            this.createdDate = createdDate;
        } else {
            this.createdDate = createdDate;
            return;
        }
    }

    public LocalDate getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDate updatedDate) {
        if (updatedDate == null) {
            System.out.println("Created date cannot be null");
            System.out.println("Please enter again: ");
            createdDate = LocalDate.parse(sc.nextLine());
            this.updatedDate = updatedDate;
        } else {
            this.updatedDate = updatedDate;
            return;
        }
    }


}
