public class InjuryEvent extends MatchEvent {
    private final Player player;

    public InjuryEvent(int minute, Player player) {
        super(minute);
        this.player = player;
    }

    public Player getPlayer() {
        return player;
    }

    @Override
    public void apply() {
        player.markInjured();
    }
}
