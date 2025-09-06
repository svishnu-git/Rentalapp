package javaassignmentvishnu;

public class Property {
    private String propertyId;
    private String address;
    private String type;
    private double rent;
    private String status;
    private int bedrooms;

    public Property(String address, String type, double rent, int bedrooms) {
        this.propertyId = java.util.UUID.randomUUID().toString().substring(0, 8);
        this.address = address;
        this.type = type;
        this.rent = rent;
        this.status = "VACANT";
        this.bedrooms = bedrooms;
    }

    public String getPropertyId() { return propertyId; }
    public String getAddress() { return address; }
    public String getType() { return type; }
    public double getRent() { return rent; }
    public void setRent(double rent) { this.rent = rent; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public int getBedrooms() { return bedrooms; }

    public boolean isAvailable() {
        return status.equals("VACANT");
    }

    public void markOccupied() {
        status = "OCCUPIED";
    }

    public void markVacant() {
        status = "VACANT";
    }

    public double calculateMaintenance() {
        return rent * 0.1; }

    public String getPropertyInfo() {
        return type + " at " + address + " - Rent: $" + rent + " - Status: " + status;
    }
}

class Apartment extends Property {
    private double maintenanceFee;
    private boolean hasGym;

    public Apartment(String address, double rent, int bedrooms, double maintenanceFee, boolean hasGym) {
        super(address, "APARTMENT", rent, bedrooms);
        this.maintenanceFee = maintenanceFee;
        this.hasGym = hasGym;
    }

    @Override
    public double calculateMaintenance() {
        return super.calculateMaintenance() + maintenanceFee;
    }

    @Override
    public String getPropertyInfo() {
        return super.getPropertyInfo() + " - Maintenance: $" + calculateMaintenance() + 
               (hasGym ? " (with Gym)" : "");
    }
}

class House extends Property {
    private double gardenMaintenance;
    private boolean hasGarage;

    public House(String address, double rent, int bedrooms, double gardenMaintenance, boolean hasGarage) {
        super(address, "HOUSE", rent, bedrooms);
        this.gardenMaintenance = gardenMaintenance;
        this.hasGarage = hasGarage;
    }

    @Override
    public double calculateMaintenance() {
        return super.calculateMaintenance() + gardenMaintenance;
    }

    @Override
    public String getPropertyInfo() {
        return super.getPropertyInfo() + " - Garden Maintenance: $" + gardenMaintenance + 
               (hasGarage ? " (with Garage)" : "");
    }
}
