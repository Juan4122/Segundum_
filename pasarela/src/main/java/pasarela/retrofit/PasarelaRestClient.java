package pasarela.retrofit;

import java.util.List;

import pasarela.dto.LoginRequest;
import pasarela.dto.UsuarioDTO;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface PasarelaRestClient {

	//USUARIOS
    
    @POST("usuarios/login")
    Call<UsuarioDTO> login(@Body LoginRequest request);
    
    @GET("/usuarios/github/{login}")
    Call<UsuarioDTO> getUsuarioByGithub(@Path("login") String login);

}
