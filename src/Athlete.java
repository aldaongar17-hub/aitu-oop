public class Athlete {
    private String name;
    private int age;
    Sport sport;
//aaaa
    public Athlete(String name, int age, Sport sport) {
        this.name = name;
        this.age = age;
        this.sport = sport;
    }

    public void displayAthlete() {
        System.out.println("Athlete name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Sport: " + sport.getSportName());
    }
}

