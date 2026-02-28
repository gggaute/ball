public class StatsRecordingObserver extends MatchObserver {


    public StatsRecordingObserver(Match match) {
        super(match);
    }

    @Override
    public void fireMatchFinished() {
        Club home = match.getHomeTeam();
        Club away = match.getAwayTeam();

        int homeGoals = match.getHomeTeamGoals();
        int awayGoals = match.getAwayTeamGoals();

        home.recordGoals(homeGoals, awayGoals);
        away.recordGoals(awayGoals, homeGoals);

        if (homeGoals > awayGoals) {
            home.addPoints(3);
        } else if (awayGoals > homeGoals) {
            away.addPoints(3);
        } else {
            home.addPoints(1);
            away.addPoints(1);
        }
    }

    @Override
    public void fireGoalScored(Club scoringTeam, Player scorer, Player assister) {
       // goal only counts if not an own goal
        if (scorer.getTeam().equals(scoringTeam)) {
            scorer.score();
        }
        if (assister != null) {
            assister.assist();
        }
    }
    
}
