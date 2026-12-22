package pasarela.oauth2;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import pasarela.dto.UsuarioDTO;
import pasarela.retrofit.PasarelaRestClient;

@Component
public class SecuritySuccessHandler implements AuthenticationSuccessHandler{
	
	@Autowired
    private PasarelaRestClient restClient;
	
	@Override
    public void onAuthenticationSuccess(HttpServletRequest request,
            HttpServletResponse response, Authentication authentication) throws IOException {

		DefaultOAuth2User oauthUser = (DefaultOAuth2User) authentication.getPrincipal();
		
		String login = (String) oauthUser.getAttributes().get("login");

		UsuarioDTO usuario = null;
		
		try {
            usuario = restClient.getUsuarioByGithub(login).execute().body();
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
		if (usuario == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
		
		Map<String, Object> claims = fetchUserInfo(usuario, true);
        claims.put("sub", usuario.getId());
        claims.put("nombre", usuario.getNombre());
        claims.put("roles", usuario.getRol());
        
        String token = JwtUtils.generateToken(claims);
        
        response.setContentType("application/json");
        response.getWriter().write(
            "{ \"token\": \"" + token + "\", " +
            "\"id\": \"" + usuario.getId() + "\", " +
            "\"nombre\": \"" + usuario.getNombre() + "\", " +
            "\"roles\": \"" + usuario.getRol() + "\" }"
        );
    }
	
    private Map<String, Object> fetchUserInfo(UsuarioDTO usuario, boolean esOauth2) {

        HashMap<String, Object> claims = new HashMap<String, Object>();
        
        claims.put("sub", usuario.getId());
        claims.put("nombre", usuario.getNombre());
        claims.put("roles", usuario.getRol());
        claims.put("oauth2", esOauth2);

        return claims;
    }
}
