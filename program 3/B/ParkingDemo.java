interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    final String number, type;
    final int hours;
    VehicleParking(String number, String type, int hours) {
        if (hours < 0) throw new IllegalArgumentException("Negative hours.");
        this.number = number;
        this.type = type;
        this.hours = hours;
    }
    void printDetails(double charge) {
        System.out.printf("%s | %s | %d hours | Rs. %.2f%n",
                number, type, hours, charge);
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    TwoWheeler(String number, int hours) {
        super(number, "Two-wheeler", hours);
    }
    public double calculateCharge() {
        return Math.min(hours, 2) * 20 + Math.max(hours - 2, 0) * 10;
    }
    public void displayParkingDetails() { printDetails(calculateCharge()); }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String number, int hours) {
        super(number, "Four-wheeler", hours);
    }
    public double calculateCharge() {
        return Math.min(hours, 2) * 50 + Math.max(hours - 2, 0) * 30;
    }
    public void displayParkingDetails() { printDetails(calculateCharge()); }
}

public class ParkingDemo {
    public static void main(String[] args) {
        ParkingCharge[] vehicles = {
            new TwoWheeler("KA01AB1234", 5),
            new FourWheeler("KA02CD5678", 4),
            new TwoWheeler("KA03EF1111", 2),
            new FourWheeler("KA04GH2222", 0)
        };
        System.out.println("--- Parking Charges ---");
        for (ParkingCharge vehicle : vehicles)
            vehicle.displayParkingDetails();
    }
}
