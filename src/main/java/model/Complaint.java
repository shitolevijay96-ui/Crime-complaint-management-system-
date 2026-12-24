import java.time.LocalDateTime;

public class Complaint {

    private int complaintId;
    private String complainantName;
    private String description;
    private String location;
    private String status;
    private LocalDateTime createdAt;

    public Complaint() {
        this.status = "PENDING";
        this.createdAt = LocalDateTime.now();
    }

    public Complaint(int complaintId, String complainantName,
                     String description, String location) {

        this.complaintId = complaintId;
        this.complainantName = complainantName;
        this.description = description;
        this.location = location;
        this.status = "PENDING";
        this.createdAt = LocalDateTime.now();
    }

    public int getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(int complaintId) {
        this.complaintId = complaintId;
    }

    public String getComplainantName() {
        return complainantName;
    }

    public void setComplainantName(String complainantName) {
        this.complainantName = complainantName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}