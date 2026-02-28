import java.util.ArrayList;
import java.util.Collection;

public abstract class MatchObserver {
    protected Match match;

    protected MatchObserver(Match match) {
        this.match = match;
    }  

    public abstract void fireMatchFinished();
    public abstract void fireGoalScored(Club scoringTeam, Player scorer, Player assister);
}
