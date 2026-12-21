
package model;

import java.time.LocalDate;

public class CrimeComplaint {

    private int complaintId;
    private String complainantName;
    private String crimeType;
    private String description;
    private String location;
    private LocalDate complaintDate;
    private String status;

    public CrimeComplaint(int complaintId,
                          String complainantName,
                          String crimeType,
                          String description,
                          String location) {

        this.complaintId = complaintId;
        this.complainantName = complainantName;
        this.crimeType = crimeType;
        this.description = description;
        this.location = location;
        this.complaintDate = LocalDate.now();
        this.status = "SUBMITTED";
    }

    public int getComplaintId() {
        return complaintId;
    }

    public String getComplainantName() {
        return complainantName;
    }

    public String getCrimeType() {
        return crimeType;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public LocalDate getComplaintDate() {
        return complaintDate;
    }

    public String getStatus() {
        return status;
    }

    public void updateStatus(String status) {
        this.status = status;
    }

    public void displayComplaint() {
        System.out.println("Complaint ID: " + complaintId);
        System.out.println("Name: " + complainantName);
        System.out.println("Crime Type: " + crimeType);
        System.out.println("Description: " + description);
        System.out.println("Location: " + location);
        System.out.println("Date: " + complaintDate);
        System.out.println("Status: " + status);
    }
}
