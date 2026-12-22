package usuarios.utils;

import org.junit.Test;
import static org.junit.Assert.*;
import usuarios.dto.UsuarioDTOGetId;
import dominio.Usuario;
import com.google.gson.Gson;

public class ClavesTest {
    @Test public void verificaSoloLaClaveCorrecta() {
        String hash = Claves.hash("ejemplo");
        assertNotEquals("ejemplo", hash);
        assertTrue(Claves.verificar("ejemplo", hash));
        assertFalse(Claves.verificar("otra", hash));
        assertFalse(Claves.verificar("ejemplo", "ejemplo"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void noTruncaClavesLargas() {
        Claves.hash("á".repeat(37));
    }

    @Test public void respuestaSinCredenciales() {
        Usuario u = new Usuario();
        u.setClave("dato-privado");
        String json = new Gson().toJson(new UsuarioDTOGetId(u));
        assertFalse(json.contains("dato-privado"));
        assertFalse(json.contains("clave"));
    }
}
