package javaassignmentvishnu;

import java.util.*;
import java.time.LocalDate;

public class RentalService {
    private List<Property> properties;
    private List<Tenant> tenants;
    private List<Lease> leases;
    private List<Payment> payments;

    public RentalService() {
        properties = new ArrayList<>();
        tenants = new ArrayList<>();
        leases = new ArrayList<>();
        payments = new ArrayList<>();
    }

    public void addProperty(Property property) {
        properties.add(property);
    }

    public void addTenant(Tenant tenant) {
        tenants.add(tenant);
    }

    public Lease createLease(String propertyId, String tenantId, int months, String rentCycle, double deposit) {
        Property property = getPropertyById(propertyId);
        Tenant tenant = getTenantById(tenantId);

        if (property != null && tenant != null && property.isAvailable()) {
            LocalDate startDate = LocalDate.now();
            LocalDate endDate = startDate.plusMonths(months);
            
            Lease lease = new Lease(propertyId, tenantId, startDate, endDate, rentCycle, deposit);
            leases.add(lease);
            
            property.markOccupied();
            tenant.addLease();
            
            return lease;
        }
        return null;
    }

    public boolean collectRent(String leaseId, double amount) {
        return collectRent(leaseId, amount, LocalDate.now(), "ON_TIME");
    }

    public boolean collectRent(String leaseId, double amount, LocalDate paymentDate, String paymentType) {
        Lease lease = getLeaseById(leaseId);
        if (lease != null && lease.isActive()) {
            Payment payment = new Payment(leaseId, amount, paymentDate, paymentType);
            payments.add(payment);
            return true;
        }
        return false;
    }

    public boolean terminateLease(String leaseId) {
        Lease lease = getLeaseById(leaseId);
        if (lease != null && lease.isActive()) {
            lease.terminateLease();
            
            Property property = getPropertyById(lease.getPropertyId());
            Tenant tenant = getTenantById(lease.getTenantId());
            
            if (property != null) property.markVacant();
            if (tenant != null) tenant.removeLease();
            
            return true;
        }
        return false;
    }

    public List<Property> getAvailableProperties() {
        List<Property> available = new ArrayList<>();
        for (Property property : properties) {
            if (property.isAvailable()) {
                available.add(property);
            }
        }
        return available;
    }

    public List<Property> getAllProperties() {
        return properties;
    }

    public List<Tenant> getAllTenants() {
        return tenants;
    }

    public List<Lease> getActiveLeases() {
        List<Lease> active = new ArrayList<>();
        for (Lease lease : leases) {
            if (lease.isActive()) {
                active.add(lease);
            }
        }
        return active;
    }

    public double getMonthlyIncome() {
        double total = 0;
        for (Payment payment : payments) {
            if (payment.getPaymentDate().getMonth() == LocalDate.now().getMonth()) {
                total += payment.getAmount();
            }
        }
        return total;
    }

    public double getOccupancyRate() {
        int occupied = 0;
        for (Property property : properties) {
            if (!property.isAvailable()) {
                occupied++;
            }
        }
        return (double) occupied / properties.size() * 100;
    }

    public String generateStatement(String leaseId) {
        Lease lease = getLeaseById(leaseId);
        if (lease != null) {
            double totalPaid = 0;
            for (Payment payment : payments) {
                if (payment.getLeaseId().equals(leaseId)) {
                    totalPaid += payment.getAmount();
                }
            }
            
            return "Statement for Lease " + leaseId + 
                   "\nTotal Paid: $" + totalPaid + 
                   "\nSecurity Deposit: $" + lease.getSecurityDeposit() +
                   "\nStatus: " + lease.getStatus();
        }
        return "Lease not found";
    }

    // Helper methods
    private Property getPropertyById(String id) {
        for (Property property : properties) {
            if (property.getPropertyId().equals(id)) {
                return property;
            }
        }
        return null;
    }

    private Tenant getTenantById(String id) {
        for (Tenant tenant : tenants) {
            if (tenant.getTenantId().equals(id)) {
                return tenant;
            }
        }
        return null;
    }

    private Lease getLeaseById(String id) {
        for (Lease lease : leases) {
            if (lease.getLeaseId().equals(id)) {
                return lease;
            }
        }
        return null;
    }
}

class Payment {
    private String paymentId;
    private String leaseId;
    private double amount;
    private LocalDate paymentDate;
    private String paymentType;

    public Payment(String leaseId, double amount, LocalDate paymentDate, String paymentType) {
        this.paymentId = java.util.UUID.randomUUID().toString().substring(0, 8);
        this.leaseId = leaseId;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentType = paymentType;
    }

    public String getPaymentId() { return paymentId; }
    public String getLeaseId() { return leaseId; }
    public double getAmount() { return amount; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public String getPaymentType() { return paymentType; }
}