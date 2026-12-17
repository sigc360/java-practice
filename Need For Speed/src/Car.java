public class Car {
    private final int speed;
    private final int  batteryDrain;
    private int battery=100;
    private int distance = 0;

    public Car(int speed, int batteryDrain){
        this.speed = speed;
        this.batteryDrain = batteryDrain;
    }

    public void drive() {
        if (batteryDrained()) {
            return;
        }
        distance += speed;
        battery -= batteryDrain;
    }

    public int distanceDriven() {
        return distance;
    }

    public int getBattery() {
        return battery;
    }

    // true = the car can NOT make another drive
    public boolean batteryDrained() {
        return battery < batteryDrain;
    }

}
