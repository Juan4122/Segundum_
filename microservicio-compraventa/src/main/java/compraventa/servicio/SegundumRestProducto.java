package compraventa.servicio;

import compraventa.dominio.Producto;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface SegundumRestProducto {
	@GET("productos/{id}")
	Call<Producto> getNombreProducto(@Path("id") String id);
}