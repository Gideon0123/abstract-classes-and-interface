
public class Main {
    public static void main(String[] args) {
        Vehicle vehicle = new Car(2025, 10000, "Ford", "Mustang");
        System.out.println(vehicle);
        vehicle.start();
        vehicle.start();
        //vehicle.setRunning(false);
        //vehicle.drive();
        System.out.println("**********************************************************");
        Car car = new Car(2020, 20000, "Toyota", "Corolla");
        System.out.println(car);
        car.isRunning = false;
        car.start();
        car.stop();
        car.start();
        car.drive();
        System.out.println("**********************************************************");
        Car car1 = new Car(1995, 50000);
        System.out.println(car1);
        car1.drive();
    }
}