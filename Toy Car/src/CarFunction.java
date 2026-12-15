public class CarFunction {

    public Car buyCar(){
        return new Car(100,0);
    }

    public int distance(Car car){
        return car.getMeters();
    }
    public String distanceDisplay(Car car) {
        return "Driven " + distance(car) + " meters";
    }

    public int batteryPercentage(Car car){
        return car.getBattery();
    }
    public String batteryDisplay(Car car) {
        int battery = batteryPercentage(car);

        if (battery == 0) {
            return "Battery empty";
        }

        return "Battery at " + battery + "%";
    }

    public void drive (Car car){
        if (car.getBattery() > 0) {
            car.setMeters(car.getMeters() + 20);
            car.setBattery(car.getBattery() - 1);
        }
    }
}
