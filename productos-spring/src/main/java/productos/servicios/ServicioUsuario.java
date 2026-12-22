package productos.servicios;

import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import productos.dominio.Usuario;
import productos.repositorio.RepositorioUsuario;

@Service
@Transactional
public class ServicioUsuario implements IServicioUsuario{

	private RepositorioUsuario repositorioU;
	private ServicioProducto servicioP;
	
	@Autowired
	public ServicioUsuario (RepositorioUsuario repositorioU, ServicioProducto servicioP) {
		this.repositorioU = repositorioU;
		this.servicioP = servicioP;
	}
	
	public void registrarUsuario(String id, String email, String nombre, String apellidos) {
		Usuario u = new Usuario(id, email, nombre, apellidos);
		repositorioU.save(u).getId();
	}
	
	public void eliminarUsuario(String id) {
		servicioP.eliminarProductosPorIdVendedor(id);
		repositorioU.deleteById(id);
	}
	
	public void modificarUsuario(String id, String nombre, String apellidos) {
		Optional<Usuario> u = repositorioU.findById(id);
		if(!u.get().getNombre().equals(nombre)) {
			u.get().setNombre(nombre);
		}
		if(!u.get().getApellidos().equals(apellidos)) {
			u.get().setApellidos(apellidos);
		}
		
		repositorioU.save(u.get());
	}
	
	public boolean existUsuario(String id) {
		return repositorioU.findById(id).isPresent();
	}
	
}
