public abstract class MatchEvent {
    private final int minute;

    protected MatchEvent(int minute) {
        if (minute < 0 || minute > 120) {
            throw new IllegalArgumentException("Invalid minute");
        }
        this.minute = minute;
    }

    public int getMinute() {
        return minute;
    }

    public abstract void apply();
}
