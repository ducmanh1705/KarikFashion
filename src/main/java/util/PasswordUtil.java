package util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    private static final int COST = 12; 

    // Hash khi đăng ký
    public static String hash(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt(COST));
    }

    // Check khi đăng nhập
    public static boolean check(String password, String hash) {
        return BCrypt.checkpw(password, hash);
    }
}
