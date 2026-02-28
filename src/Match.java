import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Match {
    private Club homeTeam;
    private Club awayTeam;
    private int homeTeamGoals;
    private int awayTeamGoals;
    private boolean finished;

    private final List<MatchEvent> eventsHappenedInMatch;

    Collection<MatchObserver> observers;

    public Match(Club homeTeam, Club awayTeam) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.homeTeamGoals = 0;
        this.awayTeamGoals = 0;
        this.finished = false;
        this.observers = new ArrayList<>();
        this.eventsHappenedInMatch = new ArrayList<>();
    }

    public void addObserver(MatchObserver observer) {
        observers.add(observer);
    }
    public Club getHomeTeam() {
        return homeTeam;
    }

    public Club getAwayTeam() {
        return awayTeam;
    }

    public int getHomeTeamGoals() {
        return homeTeamGoals;
    }

    public int getAwayTeamGoals() {
        return awayTeamGoals;
    }

    public void startMatch() {
        if (finished) {
            throw new IllegalStateException("Match already finished");
        }

        // both teams select 11
        homeTeam.selectStartingEleven();
        awayTeam.selectStartingEleven();

        // register match with the club and its players + coach
        homeTeam.registerMatchPlayed(this);
        awayTeam.registerMatchPlayed(this);
}

    public void goalScored(int minute, Club scoringTeam, Player scorer, Player assister) {
        if (finished) {
            throw new IllegalStateException("Match is already finished.");
        }
        if (scoringTeam.equals(homeTeam)) {
            homeTeamGoals++;
        } else if (scoringTeam.equals(awayTeam)) {
            awayTeamGoals++;
        } else {
            throw new IllegalArgumentException("Scoring team must be either home or away team.");
        }
        eventsHappenedInMatch.add(new GoalEvent(minute, scorer, assister));
        notifyGoalScored(scoringTeam, scorer, assister);
    }

    public void finishMatch() {
        finished = true;
        notifyMatchFinished();
    }

// do this for specific type of observers. lets make one for stats and one for smth else

    private void notifyGoalScored(Club scoringTeam, Player scorer, Player assister) {
        for (MatchObserver observer : observers) {
            observer.fireGoalScored(scoringTeam, scorer, assister);
        }
    }

    public String summary() {
        return homeTeam.getName() + " " + homeTeamGoals + " - " + awayTeamGoals + " " + awayTeam.getName();
    }

    private void notifyMatchFinished() {
        for (MatchObserver observer : observers) {
            observer.fireMatchFinished();
        }
    }

}