public class Sportclubs {
    public static void main(String[] args) {
//aaa
        Sport football = new Sport("Football", 11);
        Athlete athlete1 = new Athlete("Alex", 20, football);

        football.display();
        System.out.println();
        athlete1.displayAthlete();
    }
}
