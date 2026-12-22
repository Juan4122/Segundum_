package compraventa.servicio;

import java.io.IOException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface IServicioCompraventas {
	
	public String efectuarCompraventa(String idProducto, String idComprador, String idVendedor) throws IOException;
	
	public Page<CompraventaResumen> recuperarCompras(String idUsuario, Pageable pageable);
	
	public Page<CompraventaResumen> recuperarVentas(String idUsuario, Pageable pageable);
	
	public Page<CompraventaResumen> recuperarCompraventas(String idUsuarioComprador, String idUsuarioVendedor, Pageable pageable);

	public CompraventaResumen recuperarCompraventaPorId(String id);
}
