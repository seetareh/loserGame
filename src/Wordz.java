import java.io.*;
import java.util.*;

public class Wordz {
    private static Wordz inst = new Wordz();
    private Set<String> wordSet = new HashSet<>();
    private final String FILE_NAME = "data/words.txt";

    private Wordz() {
        loadWords();
    }
    public static Wordz getInstance() {
        return inst;
    }

    private void loadWords() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) wordSet.add(line.trim().toLowerCase());
        } catch (IOException e) {
            System.out.println("cant load words..");
        }
    }

    public void saveAll() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (String w : wordSet) pw.println(w);
        } catch (IOException e) {
            System.out.println("error saving words :(");
        }
    }

    public String pickWord() {
        if (wordSet.isEmpty()) return null;
        List<String> list = new ArrayList<>(wordSet);
        return list.get(new Random().nextInt(list.size()));
    }

    public void addWord(Scanner sc) {
        System.out.print("type new word: ");
        String w = sc.nextLine().trim().toLowerCase();
        if (wordSet.contains(w)) { System.out.println("word already there!"); return; }
        wordSet.add(w); saveAll(); System.out.println("word added okk!");
    }

    public boolean isEmpty() {
        return wordSet.isEmpty();
    }
    public void addWordByUser() {
        addWord(new Scanner(System.in));
    }
}
