import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SeasonFileSaver {
    public static void saveMatches(List<Match> matches, Path file) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (Match match : matches) {
                writer.write(match.summary());
                writer.newLine();
            }
        }
    }

    public static void saveStandings(League league, Path file) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (Club club : league.getStandings()) {
                writer.write(
                    club.getName() + "," +
                    club.getPoints() + "," +
                    club.getGoalDifference()
                );
                writer.newLine();
            }
        }
    }
}
