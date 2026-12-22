package compraventa.repositorio;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import compraventa.dominio.CompraVenta;

@Repository
public interface RepositorioCompraventasMongo extends IRepositorioCompraventas, MongoRepository<CompraVenta, String> {
	Page<CompraVenta> findByIdComprador(String idComprador, Pageable pageable);
    Page<CompraVenta> findByIdVendedor(String idVendedor, Pageable pageable);
    Page<CompraVenta> findByIdCompradorAndIdVendedor(String idComprador, String idVendedor, Pageable pageable);
}
