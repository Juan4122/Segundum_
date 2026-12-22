package usuarios.servicios;


import dominio.Usuario;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface SegundumRestClient {
	
	@GET("usuarios/{id}")
	Call<Usuario> getNombreUsuario(@Path("id") String id);

}
