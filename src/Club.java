import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Club implements Comparable<Club> {
    private String name;
    private Manager manager;
    private List<Player> squad;
    private List<Player> startingEleven;
    private List<Match> matchesPlayed;
    private int points;
    private int goalsFor;
    private int goalsAgainst;

    public Club(String name) {
        this.name = name;
        this.manager = null;
        this.squad = new ArrayList<>();
        this.startingEleven = new ArrayList<>();
        this.matchesPlayed = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        if (this.manager != null) {
            this.manager.setClub(null);
        }
        this.manager = manager;
        if (manager != null) {
            manager.setClub(this);
        }
    }

    public List<Player> getSquad() {
        return new ArrayList<>(squad);
    }

    public List<Player> getStartingEleven() {
        return new ArrayList<>(startingEleven);
    }  

    public List<Match> getMatchesPlayed() {
        return new ArrayList<>(matchesPlayed);
    }
    public int getPoints() {
        return points;
    }

    public int getGoalsFor() {
        return goalsFor;
    }

    public int getGoalsAgainst() {
        return goalsAgainst;
    }

    public int getGoalDifference() {
        return goalsFor - goalsAgainst;
    }

    public void addPlayer(Player player) {
        if (squad.size() >= 25) {
            throw new IllegalStateException("Squad cannot have more than 25 players.");
        }
        if (player.getTeam() != null) {
            throw new IllegalStateException("Player already belongs to a club.");
        }
        squad.add(player);
        player.setTeam(this);
    }

    public void removePlayer(Player player) {
        squad.remove(player);
    }

    public void registerMatchPlayed(Match match) {
        manager.registerMatchPlayed(match);

        for (Player player : startingEleven) {
            player.registerMatchPlayed(match);
        }

        matchesPlayed.add(match);
    }

    public void recordGoals(int goalsFor, int goalsAgainst) {
        this.goalsFor += goalsFor;
        this.goalsAgainst += goalsAgainst;
    }

    public void addPoints(int points) {
        this.points += points;
    }

    public void selectStartingEleven() {
        this.startingEleven = manager.selectStartingEleven();
    }

    public List<Player> getAvailablePlayers() {
        return getPlayersPredicate(p -> !p.isInjured());
    }

    public List<Player> getPlayersByPosition(String position) {
        return getPlayersPredicate(p -> String.valueOf(p.getPosition()).equalsIgnoreCase(position));
    }

    public List<Player> getPlayersPredicate(Predicate<Player> predicate) {
        return getSquad()
                .stream()
                .filter(predicate)
                .collect(Collectors.toList());

    }

    @Override
    public int compareTo(Club other) {
        // 1. points
        int pointComparison = Integer.compare(other.points, this.points);
        if (pointComparison != 0) {
            return pointComparison;
        }

        // 2. goal difference
        int goalDiffComparison =
                Integer.compare(other.getGoalDifference(), this.getGoalDifference());
        if (goalDiffComparison != 0) {
            return goalDiffComparison;
        }

        // 3. goals scored
        return Integer.compare(other.goalsFor, this.goalsFor);
    }
}
