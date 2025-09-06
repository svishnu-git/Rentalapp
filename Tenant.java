package javaassignmentvishnu;

public class Tenant {
    private String tenantId;
    private String name;
    private String contact;
    private double deposit;
    private int activeLeases;
    private String email;

    public Tenant(String name, String contact, String email, double deposit) {
        this.tenantId = java.util.UUID.randomUUID().toString().substring(0, 8);
        this.name = name;
        this.contact = contact;
        this.email = email;
        this.deposit = deposit;
        this.activeLeases = 0;
    }

   
    public String getTenantId() { return tenantId; }
    public String getName() { return name; }
    public String getContact() { return contact; }
    public String getEmail() { return email; }
    public double getDeposit() { return deposit; }
    public void setDeposit(double deposit) { this.deposit = deposit; }
    public int getActiveLeases() { return activeLeases; }

    public void addLease() {
        activeLeases++;
    }

    public void removeLease() {
        if (activeLeases > 0) {
            activeLeases--;
        }
    }

    public boolean hasActiveLease() {
        return activeLeases > 0;
    }

    public String getTenantInfo() {
        return name + " (" + email + ") - Contact: " + contact + " - Active Leases: " + activeLeases;
    }
}