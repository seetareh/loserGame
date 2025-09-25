import java.util.Scanner;

public class RunGame {
   public RunGame() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      LoginStuff var2 = LoginStuff.getInstance();
      Wordz var3 = Wordz.getInstance();
      Scoresys var4 = Scoresys.getInstance();

      while(true) {
         while(true) {
            printMainMenu();
            System.out.print("Choose: ");
            String var5 = var1.nextLine().trim();
            if (var5.equals("1")) {
               User var6 = var2.logUser();
               if (var6 != null) {
                  userMenu(var6);
               }
            } else if (var5.equals("2")) {
               var2.signUpUser();
            } else {
               if (var5.equals("3")) {
                  System.out.println("Bye byee!");
                  return;
               }
               System.out.println("+-------------+");
               
               System.out.println("Invalid option.");
               System.out.println("+--------------+");

            }
         }
      }
   }

   private static void printMainMenu() {
      System.out.println("+----------------------+");
      System.out.println("|       Main Menu      |");
      System.out.println("| 1. Login             |");
      System.out.println("| 2. Signup            |");
      System.out.println("| 3. Exit              |");
      System.out.println("+----------------------+");
   }

   private static void userMenu(User var0) {
      Scanner var1 = new Scanner(System.in);
      Wordz var2 = Wordz.getInstance();
      Scoresys var3 = Scoresys.getInstance();

      while(true) {
         while(true) {
            System.out.println("+----------------------+");
            System.out.println("|      User Menu       |");
            System.out.println("| 1. Start game        |");
            System.out.println("| 2. Show leaderboard  |");
            System.out.println("| 3. Add new word      |");
            System.out.println("| 4. Exit              |");
            System.out.println("+----------------------+");
            System.out.print("Choose: ");
            String var4 = var1.nextLine().trim();
            if (var4.equals("1")) {
               if (var2.isEmpty()) {
                  System.out.println("+--------------------------------+");
                  System.out.println("|No words found! Add words first.|");
                  System.out.println("+--------------------------------+");
               } else {
                  String var5 = var2.pickWord();
                  GuessGame var6 = new GuessGame(var5, var0);
                  var6.startGame();
                  var3.save(var0);
               }
            } else if (var4.equals("2")) {
               var3.show();
            } else if (var4.equals("3")) {
               var2.addWordByUser();
            } else {
               if (var4.equals("4")) {
                  return;
               }
               System.out.println("+--------------+");
               System.out.println("Invalid option.");
               System.out.println("+--------------+");
            }
         
         }
      }
   }
}
