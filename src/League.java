import java.util.ArrayList;
import java.util.List;

public class League {
    private String name;
    private List<Club> clubs;

    public League(String name) {
        this.name = name;
        this.clubs = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Club> getClubs() {
        return new ArrayList<>(clubs);
    }

    public void addClub(Club club) {
        if (clubs.size() >= 20) {
            throw new IllegalStateException("League cannot have more than 20 clubs.");
        }
        clubs.add(club);
    }

    public void removeClub(Club club) {
        clubs.remove(club);
    }

    public List<Club> getStandings() {
        return clubs.stream()
                .sorted()
                .toList();
    }
    public void printStandings() {
        List<Club> standings = getStandings();
        int position = 1;

        for (Club club : standings) {
            System.out.println(
                position + ". " + club.getName() +
                " | Pts: " + club.getPoints() +
                " | GD: " + club.getGoalDifference() +
                " | GF: " + club.getGoalsFor()
            );
            position++;
        }
    }


    // returns top n players on the scoring charts
    public List<Player> getScoringCharts(int n) {
        return clubs.stream()
                .flatMap(club -> club.getSquad().stream())
                .sorted((p1, p2) -> Integer.compare(p2.getGoals(), p1.getGoals()))
                .limit(n)
                .toList();
    }


    // returns the top n players on the assist charts
    public List<Player> getAssistCharts(int n) {
        return clubs.stream()
                .flatMap(club -> club.getSquad().stream())
                .sorted((p1, p2) -> Integer.compare(p2.getAssists(), p1.getAssists()))
                .limit(n)
                .toList();
    }
    
    // returns the player(s) with the most goals in the league
    public List<Player> getTopScorers() {
        int maxAmountOfGoals = clubs.stream()
                .flatMap(club -> club.getSquad().stream())
                .mapToInt(Player::getGoals)
                .max()
                .orElse(0);

        return clubs.stream()
                .flatMap(club -> club.getSquad().stream())
                .filter(player -> player.getGoals() == maxAmountOfGoals)
                .toList();
    }

    public List<Player> getTopAssisters() {
        int maxAmountOfAssists = clubs.stream()
                .flatMap(club -> club.getSquad().stream())
                .mapToInt(Player::getAssists)
                .max()
                .orElse(0);

        return clubs.stream()
                .flatMap(club -> club.getSquad().stream())
                .filter(player -> player.getAssists() == maxAmountOfAssists)
                .toList();
    }
}