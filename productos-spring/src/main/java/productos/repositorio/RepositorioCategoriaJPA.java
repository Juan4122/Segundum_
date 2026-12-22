package productos.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import productos.dominio.Categoria;

public interface RepositorioCategoriaJPA extends RepositorioCategoria, JpaRepository<Categoria, String>{
	
	@Query("SELECT c FROM Categoria "
			+ "c WHERE c.parent.id = id")
	public List<Categoria> recuperarDescendientesDeUnaCategoria(@Param("id") String id);
	
	@Query("SELECT c FROM Categoria c WHERE c.parent IS NULL")
	public List<Categoria> recuperarCategoriasRaiz();
	
}
