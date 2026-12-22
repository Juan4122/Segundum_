package productos.repositorio;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import productos.dominio.Estado;
import productos.dominio.Producto;

public interface RepositorioProductoJPA extends RepositorioProducto, JpaRepository<Producto, String>{

	@Query("SELECT p FROM Producto "
			+ "p WHERE YEAR(p.fechaPublicacion) = :anyo "
			+ "AND MONTH(p.fechaPublicacion) = :mes "
			+ "ORDER BY p.visualizaciones DESC")
	public Page<Producto> historialMes(@Param("mes") int mes, @Param("anyo") int anyo, Pageable pageable);
	
	//Cambiarlo
	//@Query("SELECT p FROM Producto p WHERE p.idVendedor = :vendedor ORDER BY p.visualizaciones DESC")
	//public Page<Producto> buscarPorIdVendedor(String idVendedor, Pageable pageable);
	
	@Query("SELECT p FROM Producto p WHERE "
		    + "(:idCategoria IS NULL OR p.categoria.id = :idCategoria) "
		    + "AND (:descripcion IS NULL OR p.descripcion LIKE CONCAT('%', :descripcion, '%')) "
		    + "AND (:estado IS NULL OR p.estado = :estado) "
		    + "AND (:precioMax IS NULL OR p.precio <= :precioMax)")
	Page<Producto> buscarConFiltros(@Param("idCategoria") String idCategoria,
		                                @Param("descripcion") String descripcion,
		                                @Param("estado") Estado estado,
		                                @Param("precioMax") Double precioMax,
		                                Pageable pageable);
}
