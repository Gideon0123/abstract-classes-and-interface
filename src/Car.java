import java.util.Scanner;

public class Car extends Vehicle{
    String make;
    String model;

    public Car(int year, double price) {
        super(year, price);
    }

    public Car(int year, double price, String make, String model) {
        super(year, price);
        this.make = make;
        this.model = model;
    }

    @Override
    void start() {
        //super.start();
        System.out.println(!isRunning ? make + " " + model + " is coming on " : make + " " + model + " is already on");
        isRunning = true;
    }

    @Override
    void stop() {
        //super.stop();
        System.out.println(isRunning ? make + " " + model + " is coming off " : make + " " + model + " is already off");
        isRunning = false;
    }

    @Override
    void drive() {
        super.drive();
        if (!isRunning){
            boolean choice = true;
            System.out.println("You need to start the engine first");
            Scanner scanner = new Scanner(System.in);
            while (choice){
                System.out.print("Do you want me to start the car first? ");
                String ans = String.valueOf(scanner.nextLine().toUpperCase().charAt(0));
                switch (ans){
                    case "Y" -> {
                        start();
                        System.out.println("Starting to drive now");
                        choice = false;
                    }
                    case "N" -> {
                        System.out.println("Cannot Start this vehicle");
                        choice = false;
                    }
                    default -> System.out.println("Enter a valid option");
                }
            }
        }
        else {
            System.out.println("Starting to drive now");
        }
    }

    @Override
    public String toString() {
        return "Car{" +
                "make = '" + make + '\'' +
                ", model = '" + model + '\'' +
                ", year = " + year +
                ", price = $" + price +
                ", isRunning = " + isRunning +
                '}';
    }
}
