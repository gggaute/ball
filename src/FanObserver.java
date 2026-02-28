public class FanObserver extends MatchObserver {

    private String name;
    private Club favoriteTeam;

    public FanObserver(String name, Match match, Club favoriteTeam) {
        super(match);
        this.name = name;
        this.favoriteTeam = favoriteTeam;
    }

    @Override
    public void fireGoalScored(Club scoringTeam, Player scorer, Player assister) {
        if (scoringTeam.getName().equals(favoriteTeam.getName())) {
            System.out.println(
            name + " celebrates! Goal for " + scoringTeam.getName() +
            " scored by " + scorer.getName()
        );
        }
    }

    @Override
    public void fireMatchFinished() {
        int homeGoals = match.getHomeTeamGoals();
        int awayGoals = match.getAwayTeamGoals();

        System.out.println(
            name + " sees full time: " +
            match.getHomeTeam().getName() + " " + homeGoals + " - " +
            awayGoals + " " + match.getAwayTeam().getName()
        );
    }
}
