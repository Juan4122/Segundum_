package productos.repositorio;

import java.util.List;

import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.PagingAndSortingRepository;

import productos.dominio.Categoria;

@NoRepositoryBean
public interface RepositorioCategoria extends PagingAndSortingRepository<Categoria, String>{

	public List<Categoria> recuperarDescendientesDeUnaCategoria(String id);
	public List<Categoria> recuperarCategoriasRaiz();

}
