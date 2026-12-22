package pasarela.oauth2;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import pasarela.dto.LoginRequest;
import pasarela.dto.UsuarioDTO;
import pasarela.retrofit.PasarelaRestClient;
import retrofit2.Call;


@RestController
@RequestMapping("/auth")
public class ControllerAuth {

	@Autowired
    private PasarelaRestClient restClient;
	
	
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest login) {
    	UsuarioDTO usuario = null;

        try {
            Call<UsuarioDTO> call = restClient.login(login);
            usuario = call.execute().body();
                  
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Error al verificar credenciales");
        }

        if (usuario == null || usuario.getNombre() == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Credenciales inválidas");
        }
        Map<String, Object> claims = verificarCredenciales(usuario, false);

        String token = JwtUtils.generateToken(claims);

        Map<String, Object> response = new HashMap<>();
        response.put("token", token);
        response.put("id", usuario.getId());
        response.put("nombre", usuario.getNombre());
        response.put("roles", usuario.getRol());
        
        ObjectMapper mapper = new ObjectMapper();
        String json="";
		try {
			json = mapper.writeValueAsString(response);
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
        return ResponseEntity.ok(json);

    }
    

    private Map<String, Object> verificarCredenciales(UsuarioDTO usuario, boolean esOauth2) {
    	
        HashMap<String, Object> claims = new HashMap<String, Object>();
        claims.put("sub", usuario.getId());
        claims.put("nombre", usuario.getNombre());
        claims.put("roles", usuario.getRol());
        claims.put("oauth2", esOauth2);

        return claims;
    }
    
}
