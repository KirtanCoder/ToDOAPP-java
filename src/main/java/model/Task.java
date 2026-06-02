package model;

// Task class - ek task ka model (structure)
// Task mein id, title aur status hote hain
public class Task {

    // Task ki unique ID (primary key in database)
    private int id;
    // Task ka title/heading
    private String title;
    // Task ki status (Pending, Completed, In Progress)
    private String status;

    // Empty constructor - without parameters
    public Task() {}

    // Constructor with all parameters
    public Task(int id, String title, String status) {
        this.id = id;
        this.title = title;
        this.status = status;
    }

    // ID getter - ID nikalne ke liye
    public int getId() {
        return id;
    }

    // ID setter - ID set karne ke liye
    public void setId(int id) {
        this.id = id;
    }

    // Title getter - Title nikalne ke liye
    public String getTitle() {
        return title;
    }

    // Title setter - Title set karne ke liye
    public void setTitle(String title) {
        this.title = title;
    }

    // Status getter - Status nikalne ke liye
    public String getStatus() {
        return status;
    }

    // Status setter - Status set karne ke liye
    public void setStatus(String status) {
        this.status = status;
    }
}