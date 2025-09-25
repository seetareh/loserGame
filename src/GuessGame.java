import java.util.*;

public class GuessGame {
    private String word;
    private Set <Character> tried;
    private int tries;
    private User user;
    private int wrongCount;

    public GuessGame(String w, User u) {
        word = w.toLowerCase();
        user = u;
        tried = new HashSet<>();
        tries = (word.length() <= 8) ? 5 : 8;
        wrongCount = 0;
    }

    public void startGame() {
        Scanner sc = new Scanner(System.in);

        while (tries > 0) {
            System.out.println("Word now: " + showWord());
            System.out.println("Letters used: " + tried);
            System.out.println("Life left: " + tries);

            if (checkWin()) {
                System.out.println("Yess!! You got it: " + word);
                user.addScore(word.length());
                return;
            }

            System.out.print("Enter letter: ");
            String in = sc.nextLine().toLowerCase().trim();
            if (in.length() != 1 || !Character.isLetter(in.charAt(0))) {
                System.out.println("Not found, try again...");
                continue;
            }

            char c = in.charAt(0);
            if (tried.contains(c)) {
                System.out.println(" used!!");
                continue;
            }
            tried.add(c);

            if (word.indexOf(c) >= 0) {
                System.out.println("Nice! :)");
            } else {
                System.out.println("Nopee :(");
                tries--;
                wrongCount++;
                printLaser();
            }
        }

        System.out.println("Game over!! Wordd was: " + word);
    }

    private String showWord() {
        StringBuilder sb = new StringBuilder();
        for (char ch : word.toCharArray()) {
            sb.append(tried.contains(ch) ? ch + " " : "_ ");
        }
        return sb.toString();
    }

    private boolean checkWin() {
        for (char ch : word.toCharArray()) {
            if (!tried.contains(ch)) return false;
        }
        return true;
    }

    private void printLaser() {
        String[] steps = {">>", ">> L", ">> LO", ">> LOS", ">> LOSE", ">> LOSER"};
        int step = wrongCount;
        if (step > 5) step = 5;
        System.out.println(steps[step]);
    }

    public static void main(String[] args) {
        User testUser = new User("Test", "hash", 0);
        GuessGame g = new GuessGame("pizza", testUser);
        g.startGame();
    }
}
