package usuarios.puertos;


import usuarios.eventos.UsuarioCreadoEvento;
import usuarios.eventos.UsuarioEliminarEvento;
import usuarios.eventos.UsuarioModEvento;

public interface ManejadorEventos {

	public void usuarioCreado(UsuarioCreadoEvento usuario);
	public void modificarUsuario(UsuarioModEvento usuario);
	public void eliminarUsuario(UsuarioEliminarEvento usuario);
}
