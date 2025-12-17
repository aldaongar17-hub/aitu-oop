public class Main {
    public static void main(String[] args) {
        Sport football = new Sport("Football", 11);
        Athlete athlete1 = new Athlete("Allazhar", 18, football);
    //sadasd
        football.display();
        System.out.println();
        athlete1.displayAthlete();
    }
}