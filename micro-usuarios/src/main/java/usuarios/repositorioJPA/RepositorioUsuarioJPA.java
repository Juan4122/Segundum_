package usuarios.repositorioJPA;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;

import dominio.Usuario;
import usuarios.repositorio.RepositorioJPA;
import usuarios.repositorio.RepositorioUsuario;
import usuarios.utils.EntityManagerHelper;

public class RepositorioUsuarioJPA extends RepositorioJPA<Usuario> implements RepositorioUsuario{

	@Override
	public Class<Usuario> getClase() {
		return Usuario.class;
	}

	@Override
	public boolean existeEmail(String email) {
		EntityManager em = EntityManagerHelper.getEntityManager();
        String query = "SELECT COUNT(u) FROM Usuario u WHERE u.email = :email";
        Long count = em.createQuery(query, Long.class)
                       .setParameter("email", email)
                       .getSingleResult();
        return count > 0;
	}

	@Override
	public Usuario buscarPorEmail(String email) {
		EntityManager em = EntityManagerHelper.getEntityManager();
        String query = "SELECT u FROM Usuario u WHERE u.email = :email";
        try {
            return em.createQuery(query, Usuario.class)
                     .setParameter("email", email)
                     .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
	}

	@Override
	public Usuario buscarPorEmailYClave(String email, String clave) {
        Usuario usuario = buscarPorEmail(email);
        return usuario != null && usuarios.utils.Claves.verificar(clave, usuario.getClave()) ? usuario : null;
    }

	@Override
	public Usuario buscarPorGitHub(String gitHubLogin) {
		EntityManager em = EntityManagerHelper.getEntityManager();
        String query = "SELECT u FROM Usuario u WHERE u.gitHubLogin = :gitHubLogin";
        try {
            return em.createQuery(query, Usuario.class)
                     .setParameter("gitHubLogin", gitHubLogin)
                     .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
	}

}
