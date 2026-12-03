class Vehicle {
    protected String registration;
    protected String make;
    protected int year;

    public Vehicle(String registration, String make, int year) {
        this.registration = registration;
        this.make = make;
        this.year = year;
    }

    public double annualLicenceFee() {
        return 5000;
    }

    public void display() {
        System.out.println(registration + " | "
                + make + " | " + year
                + " | Licence: KSh "
                + annualLicenceFee());
    }
}

class Car extends Vehicle {
    private int seats;

    public Car(String registration, String make,
               int year, int seats) {
        super(registration, make, year);
        this.seats = seats;
    }

    @Override
    public double annualLicenceFee() {
        return 3000 + seats * 200;
    }
}

class Lorry extends Vehicle {
    private double loadCapacity;

    public Lorry(String registration, String make,
                 int year, double loadCapacity) {
        super(registration, make, year);
        this.loadCapacity = loadCapacity;
    }

    @Override
    public double annualLicenceFee() {
        return 5000 + loadCapacity * 1000;
    }
}

public class VehicleFleetReport {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Car("KCA 123A", "Toyota", 2022, 5),
            new Car("KCB 456B", "Honda", 2021, 4),
            new Lorry("KCC 789C", "Isuzu", 2020, 8.5)
        };

        System.out.println("VEHICLE FLEET REPORT");

        for (Vehicle vehicle : fleet) {
            vehicle.display();
        }
    }
}
