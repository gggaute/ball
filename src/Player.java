import java.util.ArrayList;
import java.util.List;

public class Player implements MatchParticipant {
    private String name;
    private int goals;
    private int assists;
    private boolean isInjured;
    private char position;
    private Club club;
    private List <Match> matchesPlayed;

    private static final char[] VALID_POSITIONS = {'F', 'M', 'D', 'G'};

    public Player(String name, char position) {
        this.name = name;
        if (!validPosition(position)) {
            throw new IllegalArgumentException("Invalid position: " + position);
        }
        this.position = position;
        this.goals = 0;
        this.assists = 0;
        this.matchesPlayed = new ArrayList<>();
        this.isInjured = false;
    }

    private boolean validPosition(char position) {
        for (char validPosition : VALID_POSITIONS) {
            if (validPosition == position) {
                return true;
            }
        }
        return false;
    }

    public String getName() {
        return name;
    }

    public int getGoals() {
        return goals;
    }

    public int getAssists() {
        return assists;
    }

    public List<Match> getMatchesPlayed() {
        return new ArrayList<>(matchesPlayed);
    }

    public int getNumberOfMatchesPlayed() {
        return matchesPlayed.size();
    }

    public boolean isInjured() {
        return isInjured;
    }

    public char getPosition() {
        return position;
    }

    public Club getTeam() {
        return club;
    }

    public void setTeam(Club club) {
        this.club = club;
    }
    
    @Override
    public void registerMatchPlayed(Match match) {
        matchesPlayed.add(match);
    }

    public void score() {
        goals++;
    }

    public void assist() {
        assists++;
    }
    
    public void markInjured() {
        isInjured = true;
    }


}
