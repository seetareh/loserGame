public class BadPassEx extends Exception {
    public BadPassEx(String msg) {
        super(msg);
    }
    public BadPassEx() {
        super("pass not goodd!");
    }
}
