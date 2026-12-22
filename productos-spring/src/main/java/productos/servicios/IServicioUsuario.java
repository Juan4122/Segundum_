package productos.servicios;

public interface IServicioUsuario {
	public void registrarUsuario(String id, String email, String nombre, String apellidos);
	public void eliminarUsuario(String id);
	public void modificarUsuario(String id, String nombre, String apellidos);
	public boolean existUsuario(String id);
}
