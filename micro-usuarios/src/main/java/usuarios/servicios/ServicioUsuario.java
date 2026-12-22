package usuarios.servicios;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import dominio.Usuario;
import usuarios.utils.Claves;
import usuarios.eventos.UsuarioCreadoEvento;
import usuarios.eventos.UsuarioEliminarEvento;
import usuarios.eventos.UsuarioModEvento;
import usuarios.puertos.PublicadorEventos;
import usuarios.repositorio.EntidadNoEncontrada;
import usuarios.repositorio.FactoriaRepositorios;
import usuarios.repositorio.RepositorioException;
import usuarios.repositorio.RepositorioUsuario;

public class ServicioUsuario implements IServicioUsuario{
	
	private RepositorioUsuario repositorio = FactoriaRepositorios.getRepositorio(Usuario.class);
	private PublicadorEventos publicador;
	
	public ServicioUsuario() {
		
	}
	
	public ServicioUsuario(PublicadorEventos publicador) {
        this.publicador = publicador;
    }
	
	private boolean comprobarEmail(String email) {
		return !repositorio.existeEmail(email);
	}
	
	@Override
	public String registrarUsuario(String email, String nombre, String apellidos, String clave, LocalDate fechaNacimiento,
			String telefono, int contadorCompras, int contadorVentas, String gitHubLogin) throws RepositorioException {
		if(email == null || email.isEmpty()) {
			throw new IllegalArgumentException("email: no debe ser nulo ni vacio");
		}else if(!comprobarEmail(email)) {
			throw new IllegalArgumentException("email ya registrado");
		}
		if(nombre == null || nombre.isEmpty()) {
			throw new IllegalArgumentException("nombre: no debe ser nulo ni vacio");
		}
		if(apellidos == null || apellidos.isEmpty()) {
			throw new IllegalArgumentException("apellidos: no debe ser nulo ni vacio");
		}
		if(clave== null || clave.isEmpty()) {
			throw new IllegalArgumentException("clave: no debe ser nulo ni vacio");
		}
		if(LocalDate.now().isBefore(fechaNacimiento) || fechaNacimiento == null) {
			throw new IllegalArgumentException("FechaNacimiento: no debe ser posterior a la fecha actual o nulo");
		}
		
		String id = repositorio.add(new Usuario(email, nombre, apellidos, Claves.hash(clave), fechaNacimiento, telefono, contadorCompras, contadorVentas, gitHubLogin));
		
		UsuarioCreadoEvento evento = new UsuarioCreadoEvento(
	            id, email, nombre, apellidos
	        );
		try {
			publicador.publicarEvento(evento);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return id;
	}
    
	@Override
	public void eliminarUsuario(String id) throws RepositorioException, EntidadNoEncontrada {
		if(id==null || id.isEmpty()) {
			throw new IllegalArgumentException("id: no debe ser nulo ni vacio");
		}
		Usuario usuario = repositorio.getById(id);
		repositorio.delete(usuario);
		
		UsuarioEliminarEvento evento = new UsuarioEliminarEvento(id);
		try {
			publicador.publicarEvento(evento);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void modificarUsuario(String id, String nombre, String apellidos, String clave, LocalDate fechaNacimiento, String telefono) throws RepositorioException, EntidadNoEncontrada  {
		if(id == null) {
			throw new IllegalArgumentException("id: no debe ser nulo");
		}
		Usuario u = recuperarUsuario(id);
		if(nombre != null && !nombre.isEmpty()) {
			u.setNombre(nombre);
		}
		if(apellidos != null && !apellidos.isEmpty()) {
			u.setApellidos(apellidos);
		}
		if(clave != null && !clave.equals("")) {
			u.setClave(Claves.hash(clave));
		}
		if(fechaNacimiento != null) {
			u.setFechaNacimiento(fechaNacimiento);
		}
		if(telefono != null && !telefono.equals("")) {
			u.setTelefono(telefono);
		}
		Usuario nuevo = new Usuario(u.getEmail(), u.getNombre(), 
				u.getApellidos(), u.getClave(), 
				u.getFechaNacimiento(), u.getTelefono()
				,u.getContadorCompras(), u.getContadorVentas(), u.getGitHubLogin());
		nuevo.setId(u.getId());
		repositorio.update(nuevo);
		
		UsuarioModEvento evento = new UsuarioModEvento(id, nombre, apellidos);
		try {
			publicador.publicarEvento(evento);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	/**
     * Recupera un usuario de la base de datos a partir de su identificador.
     * 
     * @param id identificador del usuario
     * @return el objeto {@link Usuario} correspondiente al ID proporcionado
     * @throws RepositorioException si ocurre un error de acceso al repositorio
     * @throws EntidadNoEncontrada si no se encuentra el usuario
     */
	@Override
	public Usuario recuperarUsuario(String id) throws RepositorioException, EntidadNoEncontrada {
		if(id == null || id.isEmpty()) {
			throw new IllegalArgumentException("id: no debe ser nulo ni vacio");
		}
		return repositorio.getById(id);
	}
	/**
     * Recupera todos los usuarios registrados en la base de datos.
     * 
     * @return una lista con todos los objetos {@link Usuario} almacenados
     * @throws RepositorioException si ocurre un error al acceder a la base de datos
     * @throws IllegalArgumentException si no existen usuarios registrados
     */
	@Override
	public List<Usuario> recuperarTodosUsuarios() throws RepositorioException {
		List<Usuario> listaU = repositorio.getAll();
		
		return listaU == null ? Collections.emptyList() : listaU;
		
	}
	
	public String verificarUsuario(String email, String clave) throws RepositorioException{
		Usuario u = repositorio.buscarPorEmailYClave(email, clave);
		
		if(u==null) {
			return null;
		}else {
			return u.getId();
		}
	}
	
	@Override
	public Usuario buscarUsuarioPorEmail(String email) {
		return repositorio.buscarPorEmail(email);
	}
	
	@Override
	public Usuario login(String email, String clave) {
		return repositorio.buscarPorEmailYClave(email, clave);
	}
	@Override
	public Usuario buscarPorGitHub(String gitHubLogin) {
		return repositorio.buscarPorGitHub(gitHubLogin);
	}
	
	public void incrementarContadorCompras(String idComprador) {
		Usuario u;
		try {
			u = repositorio.getById(idComprador);
			u.increaseContadorCompras();
			repositorio.update(u);
		} catch (RepositorioException | EntidadNoEncontrada e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void incrementarContadorVentas(String idVendedor) {
		Usuario u;
		try {
			u = repositorio.getById(idVendedor);
			u.increaseContadorVentas();
			repositorio.update(u);
		} catch (RepositorioException | EntidadNoEncontrada e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
