package usuarios.servicios;

import java.time.LocalDate;
import java.util.List;

import dominio.Usuario;
import usuarios.repositorio.EntidadNoEncontrada;
import usuarios.repositorio.RepositorioException;

public interface IServicioUsuario {
	public String registrarUsuario(String email, String nombre, String apellidos, String clave, LocalDate fechaNacimiento, String telefono, int contadorCompras, int contadorVentas, String gitHubLogin) throws RepositorioException;

	public void eliminarUsuario(String id) throws RepositorioException, EntidadNoEncontrada;

	public void modificarUsuario(String id, String nombre, String apellidos, String clave, LocalDate fechaNacimiento, String telefono) throws RepositorioException, EntidadNoEncontrada;

	public Usuario recuperarUsuario(String id) throws RepositorioException, EntidadNoEncontrada;

	public List<Usuario> recuperarTodosUsuarios() throws RepositorioException;
	
	public String verificarUsuario(String email, String clave) throws RepositorioException;
	
	public Usuario buscarUsuarioPorEmail(String email);
	
	public Usuario login(String email, String clave);

	Usuario buscarPorGitHub(String gitHubLogin);
	
	public void incrementarContadorCompras(String idComprador);
	
	public void incrementarContadorVentas(String idVendedor);
}
