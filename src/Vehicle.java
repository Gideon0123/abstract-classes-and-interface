
public abstract class Vehicle {
    //String make;
    //String model;
    int year;
    double price;
    boolean isRunning = false;

    public Vehicle( int year, double price) {
        //this.make = make;
        //this.model = model;
        this.year = year;
        this.price = price;
    }

    //public String getMake() {
    //    return make;
    //}

    //public void setMake(String make) {
    //    this.make = make;
    //}

    //public String getModel() {
    //    return model;
    //}

    //public void setModel(String model) {
        //    this.model = model;
    //}

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isRunning() {
        return isRunning;
    }

    public void setRunning(boolean running) {
        isRunning = running;
    }

    abstract void start();

    abstract void stop();

    void drive(){
        System.out.println(isRunning ? "Adjust gear " : "You need to turn on the Vehicle ");
    }

    @Override
    public abstract String toString();
}
