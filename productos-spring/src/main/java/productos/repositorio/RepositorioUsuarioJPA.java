package productos.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import productos.dominio.Usuario;

public interface RepositorioUsuarioJPA extends JpaRepository<Usuario, String>, RepositorioUsuario{

}
