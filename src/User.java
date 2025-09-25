public class User {
    private String name;
    private String passHash;
    private int score;

    public User(String name, String passHash, int score) {
        this.name = name;
        this.passHash = passHash;
        this.score = score;
    }

    public String getName() {
        return name;
    }
    public String getPassHash() {
        return passHash;
    }
    public int getScore() {
        return score;
    }

    public void addScore(int amt) {
        score += amt; 
    }
    public void subScore(int amt) {
        score = Math.max(0, score - amt);
    }

    public void changePass(String oldH, String newH) throws BadPassEx {
        if (!passHash.equals(oldH)) throw new BadPassEx("old pass wrong!!");
        passHash = newH;
    }

    @Override
    public String toString() {
        return name + ":" + passHash + ":" + score;
    }
}
