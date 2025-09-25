public class DupWordEx extends Exception {
    public DupWordEx(String msg) {
        super(msg);
    }

    public DupWordEx() {
        super("word already exists!");
    }
}
