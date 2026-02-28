public class Simulator {
    public static void main(String[] args) {

        // --- Create League ---
        League league = new League("Premier League");

        // --- Create Clubs & Managers ---
        Club city = new Club("Manchester City");
        Manager cityManager = new Manager("Pep Guardiola");
        city.setManager(cityManager);


        Club arsenal = new Club("Arsenal");
        Manager arsenalManager = new Manager("Mikel Arteta");
        arsenal.setManager(arsenalManager);

        league.addClub(city);
        league.addClub(arsenal);

        // --- Create Players ---
        for (int i = 1; i <= 25; i++) {
            city.addPlayer(new Player("City Player " + i, 'M'));
            arsenal.addPlayer(new Player("Arsenal Player " + i, 'M'));
        }

        // Injure one player so he cannot be selected
        city.getSquad().get(0).markInjured();

        // --- Create Match ---
        Match match = new Match(city, arsenal);

        // --- Observers ---
        StatsRecordingObserver statsObserver = new StatsRecordingObserver(match);
        FanObserver cityFan = new FanObserver("City Fan", match, city);
        FanObserver arsenalFan = new FanObserver("Arsenal Fan", match, arsenal);

        match.addObserver(statsObserver);
        match.addObserver(cityFan);
        match.addObserver(arsenalFan);

        // --- Play Match ---
        match.startMatch();

        Player cityScorer = city.getStartingEleven().get(0);
        Player arsenalScorer = arsenal.getStartingEleven().get(0);

        match.goalScored(22, city, cityScorer, null);
        match.goalScored(45, arsenal, arsenalScorer, null);
        match.goalScored(78, city, cityScorer, null);

        match.finishMatch();

        // --- Print Standings ---
        System.out.println("\n=== League Standings ===");
        int position = 1;
        for (Club club : league.getStandings()) {
            System.out.println(
                position++ + ". " + club.getName()
                + " | Points: " + club.getPoints()
                + " | GD: " + club.getGoalDifference()
                + " | GF: " + club.getGoalsFor()
            );
        }

        // --- Example Queries ---
        System.out.println("\nMatches played by " + cityManager.getName() + ": "
                + cityManager.getMatchesManaged().size());

        System.out.println("Matches played by " + cityScorer.getName() + ": "
                + cityScorer.getNumberOfMatchesPlayed());
    }
}
