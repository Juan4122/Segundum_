package productos.servicios;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import productos.dominio.Estado;
import productos.dominio.Producto;
import repositorio.EntidadNoEncontrada;
import repositorio.RepositorioException;


public interface IServicioProducto {
	public String registrarProducto(String titulo, String descripcion, double precio, Estado estado, 
			String categoria, boolean envioDisponible, String idVendedor) throws RepositorioException, EntidadNoEncontrada;

	public void establecerLugarRecogida(String idProducto, double longitud, double latitud, String descripcion) throws RepositorioException, EntidadNoEncontrada;
	
	public void modificarDatosProducto(String idProducto, Double precio, String descipcion) throws RepositorioException, EntidadNoEncontrada;
	
	public void modificarVisualizaciones(String idProducto) throws RepositorioException, EntidadNoEncontrada;
	
	public Page<ProductoResumen> historialMes(int mes, int anyo, Pageable pageable) throws RepositorioException;
	
	public Page<ProductoResumen> buscarProductosVenta(String idCategoria, String descripcion, Estado estado, Double precioMax, Pageable pageable) throws RepositorioException, EntidadNoEncontrada;
	
	public void eliminarProducto(String id) throws RepositorioException, EntidadNoEncontrada;

	public Producto recuperarProducto(String id) throws RepositorioException, EntidadNoEncontrada;

	public Page<ProductoResumen> recuperarTodosProductos(Pageable pageable) throws RepositorioException;
	
	public void modificarProducto(Producto p) throws RepositorioException, EntidadNoEncontrada;
	
	public Page<ProductoResumen> recuperarProductosPorIdVendedor(String idVendedor, Pageable pageable) throws RepositorioException;
	
	public void efectuarCompraventa(String idProducto) throws RepositorioException, EntidadNoEncontrada;
}
