public class Player {
    private final String name;
    private final String team;
    private final int number;

    public Player(String name, String team, int number) {
        this.name = name;
        this.team = team;
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public String getTeam() {
        return team;
    }

    public int getNumber() {
        return number;
    }
}