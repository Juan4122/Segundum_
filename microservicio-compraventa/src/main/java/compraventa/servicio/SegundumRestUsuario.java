package compraventa.servicio;

import compraventa.dominio.Usuario;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface SegundumRestUsuario {
	@GET("/usuarios/{id}")
	Call<Usuario> getNombreUsuario(@Path("id") String id);
}
