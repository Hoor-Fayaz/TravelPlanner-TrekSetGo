package ui;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Jaweria
 */
public class Trip {
    
    private String startDate;
    private String endDate;
    private String destination;
    private String budget;

    public Trip(String startDate, String endDate, String destination, String budget) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.destination = destination;
        this.budget = budget;
    }

    // Getters
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public String getDestination() { return destination; }
    public String getBudget() { return budget; }

    // Setters (if needed)
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
    public void setDestination(String destination) { this.destination = destination; }
    public void setBudget(String budget) { this.budget = budget; }

    // Helper methods
    public String toCSV() {
        return startDate + "," + endDate + "," + destination + "," + budget;
    }

    public String[] toRow() {
        return new String[]{startDate, endDate, destination, budget};
    }
}


