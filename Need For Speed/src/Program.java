public class Program {
    public static void main(String[] args){
        new Program();
    }
    public Program(){
        RaceTrack track = new RaceTrack(100);

        // Fresh car for each test, because racing uses up the battery
        System.out.println("Nitro:    " + result(track.canFinishRace(NeedForSpeed.nitro())));
        System.out.println("Mercedes: " + result(track.canFinishRace(NeedForSpeed.mercedes())));
        System.out.println("BMW:      " + result(track.canFinishRace(NeedForSpeed.bmw())));
    }
    private static String result(boolean finished) {
        return finished ? "can finish the race" : "cannot finish the race";
    }
}