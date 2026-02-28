import java.util.ArrayList;
import java.util.List;

public class Manager implements MatchParticipant {
    private String name;
    private Club club;
    private List<Match> matchesManaged;

    public Manager(String name) {
        this.name = name;
        this.club = null;
        this.matchesManaged = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setClub(Club club) {
        this.club = club;
    }  

    @Override
    public void registerMatchPlayed(Match match) {
        this.matchesManaged.add(match);
    }

    public List<Player> selectStartingEleven() {
        List<Player> startingEleven = new ArrayList<>();

        for (Player player : club.getSquad()) {
            if (!player.isInjured()) {
                startingEleven.add(player);
            }
            if (startingEleven.size() == 11) {
                break;
            }
        }

        if (startingEleven.size() < 11) {
            throw new IllegalStateException("Not enough available players for starting eleven");
        }

        return startingEleven;
    }

    public List<Match> getMatchesManaged() {
        return new ArrayList<>(matchesManaged);
    }


}
