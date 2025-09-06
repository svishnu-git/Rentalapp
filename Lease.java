package javaassignmentvishnu;

import java.time.LocalDate;

public class Lease {
    private String leaseId;
    private String propertyId;
    private String tenantId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String rentCycle;
    private String status;
    private double securityDeposit;

    public Lease(String propertyId, String tenantId, LocalDate startDate, LocalDate endDate, 
                String rentCycle, double securityDeposit) {
        this.leaseId = java.util.UUID.randomUUID().toString().substring(0, 8);
        this.propertyId = propertyId;
        this.tenantId = tenantId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rentCycle = rentCycle;
        this.status = "ACTIVE";
        this.securityDeposit = securityDeposit;
    }

    // Getters and setters
    public String getLeaseId() { return leaseId; }
    public String getPropertyId() { return propertyId; }
    public String getTenantId() { return tenantId; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getRentCycle() { return rentCycle; }
    public String getStatus() { return status; }
    public double getSecurityDeposit() { return securityDeposit; }

    public boolean isActive() {
        return status.equals("ACTIVE");
    }

    public boolean isExpired() {
        return LocalDate.now().isAfter(endDate);
    }

    public void terminateLease() {
        status = "TERMINATED";
    }

    public void renewLease(int months) {
        endDate = endDate.plusMonths(months);
        status = "ACTIVE";
    }

    public String getLeaseInfo() {
        return "Lease " + leaseId + ": Property " + propertyId + " -> Tenant " + tenantId + 
               " (" + startDate + " to " + endDate + ") - Status: " + status;
    }
}