public class GoalEvent extends MatchEvent {
    private final Player scorer;
    private final Player assister;

    public GoalEvent(int minute, Player scorer, Player assister) {
        super(minute);
        this.scorer = scorer;
        this.assister = assister;
    }

    public Player getScorer() {
        return scorer;
    }

    public Player getAssister() {
        return assister;
    }

    @Override
    public void apply() {
        scorer.score();
        if (assister != null) {
            assister.assist();
        }
    }
}
