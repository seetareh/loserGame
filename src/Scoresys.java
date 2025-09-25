import java.io.*;
import java.util.*;

public class Scoresys {
    private static Scoresys inst = new Scoresys();
    private Map<String, Integer> scores = new HashMap<>();
    private final String FILE_NAME = "data/scores.txt";

    private Scoresys() { loadScores(); }
    public static Scoresys getInstance() { return inst; }

    private void loadScores() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 2) scores.put(p[0], Integer.parseInt(p[1]));
            }
        } catch (IOException e) { System.out.println("cant load scores.."); }
    }

    public void save(User u) {
        scores.put(u.getName(), u.getScore());
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Map.Entry<String, Integer> e : scores.entrySet()) pw.println(e.getKey() + "," + e.getValue());
        } catch (IOException e) { System.out.println("error saving scores :("); }
    }

    public void show() {
        System.out.println("=== Leaderboard ===");
        List<Map.Entry<String, Integer>> list = new ArrayList<>(scores.entrySet());
        list.sort((a, b) -> b.getValue() - a.getValue());
        for (Map.Entry<String, Integer> e : list) System.out.println(e.getKey() + " --- " + e.getValue());
    }
}
