import java.security.MessageDigest;

public class Utilz {
    public static String makeHash(String txt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] data = md.digest(txt.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : data) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            return "ERR_" + txt;
        }
    }

    public static void checkPass(String p) throws BadPassEx {
        if (p == null || p.length() < 8) throw new BadPassEx("pass too short!!");
        if (!p.matches(".*[a-z].*")) throw new BadPassEx("need small letter");
        if (!p.matches(".*[A-Z].*")) throw new BadPassEx("need BIG letter");
        if (!p.matches(".*\\d.*")) throw new BadPassEx("need number bro");
        if (!p.matches(".*[!@#$%^&*()_+\\-=[\\\\]{};':\"\\\\|,.<>/?].*")) 
            throw new BadPassEx("add some symbol pls");
    }
}
