package usuarios.utils;

import java.nio.charset.StandardCharsets;
import org.mindrot.jbcrypt.BCrypt;

public final class Claves {
    private Claves() {}

    private static boolean valida(String clave) {
        return clave != null && !clave.isEmpty() && clave.getBytes(StandardCharsets.UTF_8).length <= 72;
    }

    public static String hash(String clave) {
        if (!valida(clave)) throw new IllegalArgumentException("La clave debe tener de 1 a 72 bytes UTF-8");
        return BCrypt.hashpw(clave, BCrypt.gensalt(12));
    }

    public static boolean verificar(String clave, String hash) {
        if (!valida(clave) || hash == null || !hash.startsWith("$2a$12$")) return false;
        return BCrypt.checkpw(clave, hash);
    }
}
