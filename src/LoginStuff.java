import java.io.*;
import java.util.*;

public class LoginStuff {
    private static LoginStuff inst = new LoginStuff();
    private Map<String, User> userMap = new HashMap<>();
    private final String FILE_NAME = "data/users.txt";

    private LoginStuff() { loadUsers(); }
    public static LoginStuff getInstance() { return inst; }

    private void loadUsers() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 3) userMap.put(p[0], new User(p[0], p[1], Integer.parseInt(p[2])));
            }
        } catch (IOException e) { System.out.println("can't load users file.."); }
    }

    public void saveAll() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (User u : userMap.values()) pw.println(u.getName() + "," + u.getPassHash() + "," + u.getScore());
        } catch (IOException e) { System.out.println("error saving users :("); }
    }

    public void signUpUser(Scanner sc) {
        System.out.print("enter your name: ");
        String uname = sc.nextLine().trim();
        if (userMap.containsKey(uname)) { System.out.println("that username already taken!"); return; }

        System.out.print("enter pass: ");
        String pass = sc.nextLine().trim();
        try {
            Utilz.checkPass(pass);
            String hash = Utilz.makeHash(pass);
            User u = new User(uname, hash, 0);
            userMap.put(uname, u);
            saveAll();
            System.out.println("signup ok!!");
        } catch (BadPassEx e) { System.out.println("bad pass: " + e.getMessage()); }
    }

    public User logUser(Scanner sc) {
        System.out.print("username: ");
        String uname = sc.nextLine().trim();
        System.out.print("password: ");
        String pass = sc.nextLine().trim();

        User u = userMap.get(uname);
        if (u != null && u.getPassHash().equals(Utilz.makeHash(pass))) { 
            System.out.println("login okk!"); return u; 
        }
        System.out.println("wrong name or pass!!");
        return null;
    }

    public void signUpUser() { signUpUser(new Scanner(System.in)); }
    public User logUser() { return logUser(new Scanner(System.in)); }
}
