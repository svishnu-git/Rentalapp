package javaassignmentvishnu;
import java.time.LocalDate;

public class RentalAppMain {
    public static void main(String[] args) {
        RentalService service = new RentalService();

        System.out.println("=== Property Rental System Demo ===\n");

     
        Property apt1 = new Apartment("123 Main St", 1200, 2, 100, true);
        Property house1 = new House("456 Oak Ave", 2000, 3, 150, true);
        Property apt2 = new Apartment("789 Pine Rd", 900, 1, 80, false);

        service.addProperty(apt1);
        service.addProperty(house1);
        service.addProperty(apt2);

        System.out.println("All Properties:");
        for (Property property : service.getAllProperties()) {
            System.out.println(property.getPropertyInfo());
        }
        System.out.println();

      
        Tenant tenant1 = new Tenant("John Doe", "555-1234", "john@email.com", 1200);
        Tenant tenant2 = new Tenant("Jane Smith", "555-5678", "jane@email.com", 2000);

        service.addTenant(tenant1);
        service.addTenant(tenant2);

        System.out.println("All Tenants:");
        for (Tenant tenant : service.getAllTenants()) {
            System.out.println(tenant.getTenantInfo());
        }
        System.out.println();

        Lease lease1 = service.createLease(apt1.getPropertyId(), tenant1.getTenantId(), 12, "MONTHLY", 1200);
        Lease lease2 = service.createLease(house1.getPropertyId(), tenant2.getTenantId(), 6, "MONTHLY", 2000);

        System.out.println("Active Leases:");
        for (Lease lease : service.getActiveLeases()) {
            System.out.println(lease.getLeaseInfo());
        }
        System.out.println();

        System.out.println("Collecting rent:");
        System.out.println("John pays rent: " + service.collectRent(lease1.getLeaseId(), 1200));
        System.out.println("Jane pays rent with late fee: " + 
            service.collectRent(lease2.getLeaseId(), 2100, LocalDate.now().plusDays(5), "LATE"));
        System.out.println();

        System.out.println("Maintenance Charges (Polymorphism):");
        for (Property property : service.getAllProperties()) {
            System.out.println(property.getAddress() + ": $" + property.calculateMaintenance());
        }
        System.out.println();

        System.out.println("Rental Statements:");
        System.out.println(service.generateStatement(lease1.getLeaseId()));
        System.out.println();
        System.out.println(service.generateStatement(lease2.getLeaseId()));
        System.out.println();

        System.out.println("Terminating lease:");
        System.out.println("Lease terminated: " + service.terminateLease(lease1.getLeaseId()));
        System.out.println();

       
        System.out.println("=== MONTHLY REPORTS ===");
        System.out.println("Monthly Income: $" + service.getMonthlyIncome());
        System.out.println("Occupancy Rate: " + String.format("%.1f", service.getOccupancyRate()) + "%");
        System.out.println();

        System.out.println("Available Properties:");
        for (Property property : service.getAvailableProperties()) {
            System.out.println(property.getPropertyInfo());
        }
    }
}
