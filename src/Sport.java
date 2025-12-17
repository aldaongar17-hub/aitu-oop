public class Sport {
    private String sport_name;

    private int maxPlayers;

    public Sport(String sport_name, int maxPlayer){
        this.sport_name=sport_name;
        this.maxPlayers=maxPlayer;
//saa
    }
    public void display() {
        System.out.println("sport_name:" + sport_name);
        System.out.println("maxPlayer:" + maxPlayers);
    }
    public String getSportName() {
        return sport_name;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

}
