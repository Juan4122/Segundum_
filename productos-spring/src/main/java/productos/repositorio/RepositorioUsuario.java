package productos.repositorio;

import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.PagingAndSortingRepository;

import productos.dominio.Usuario;



@NoRepositoryBean
public interface RepositorioUsuario extends PagingAndSortingRepository<Usuario, String>{

}
