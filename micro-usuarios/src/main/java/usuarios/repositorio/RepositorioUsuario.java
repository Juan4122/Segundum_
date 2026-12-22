package usuarios.repositorio;

import dominio.Usuario;

public interface RepositorioUsuario extends Repositorio<Usuario, String>{
	
	boolean existeEmail(String email);
    Usuario buscarPorEmail(String email);
    Usuario buscarPorEmailYClave(String email, String clave);
    Usuario buscarPorGitHub(String gitHubLogin);
}
