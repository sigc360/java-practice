public class Car {
    public int battery;
    public int meters;

    public Car(int battery,int meters){
        this.battery = battery;
        this.meters = meters;
    }

    public int getBattery(){
        return battery;
    }
    public void setBattery(int bat){
        battery = bat;
    }
    public int getMeters(){
        return meters;
    }
    public void setMeters(int met){
        this.meters = met;
    }
}
