public class Program {
    public static void main(String[] args){
        new  Program();
    }

    public Program(){
        CarFunction cars = new CarFunction();
        Car car = cars.buyCar();

        cars.drive(car);
        cars.drive(car);
        System.out.println(cars.distanceDisplay(car));
        System.out.println(cars.batteryDisplay(car));
    }
}