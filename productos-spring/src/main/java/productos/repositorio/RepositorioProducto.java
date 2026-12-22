package productos.repositorio;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import productos.dominio.Estado;
import productos.dominio.Producto;
import repositorio.EntidadNoEncontrada;
import repositorio.RepositorioException;

@NoRepositoryBean
public interface RepositorioProducto extends PagingAndSortingRepository<Producto, String>{

	
	public Page<Producto> historialMes(int mes, int anyo, Pageable pageable) throws RepositorioException;
	
	@Query("SELECT p FROM Producto p "
			+ "WHERE p.idVendedor = :idVendedor "
			+ "AND p.estado = :estado "
			+ "AND p.precio BETWEEN :precioMin AND :precioMax")
	public Page<Producto> buscarProductosVenta(@Param("idVendedor") String idVendedor, 
            @Param("estado") Estado estado,
            @Param("precioMin") Double precioMin,
            @Param("precioMax") Double precioMax,
            Pageable pageable) throws RepositorioException, EntidadNoEncontrada;
	
	public Page<Producto> findByIdVendedor(String idVendedor, Pageable pageable) throws RepositorioException;

	public List<Producto> findByIdVendedor(String idVendedor);
	
	public Page<Producto> buscarConFiltros(String categoriaId, String descripcion, Estado estado, Double precioMax,
			Pageable pageable);
}
