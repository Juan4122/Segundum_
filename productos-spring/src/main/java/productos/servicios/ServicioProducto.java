package productos.servicios;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import productos.dominio.Estado;
import productos.dominio.LugarDeRecogida;
import productos.dominio.Producto;
import productos.repositorio.RepositorioProducto;
import productos.repositorio.RepositorioUsuario;
import repositorio.EntidadNoEncontrada;
import repositorio.RepositorioException;

@Service
@Transactional
public class ServicioProducto implements IServicioProducto {

	private RepositorioProducto repositorioP;
	private ServicioCategorias servicioC;
	private RepositorioUsuario repositorioU;
	
	@Autowired
	public ServicioProducto (RepositorioProducto repositorioP, ServicioCategorias servicioC, RepositorioUsuario repositorioU) {
		this.repositorioP = repositorioP;
		this.servicioC = servicioC;
		this.repositorioU = repositorioU;
	}
	
	public String registrarProducto(String titulo, String descripcion, double precio, Estado estado,
			String categoria, boolean envioDisponible, String idVendedor)
			throws RepositorioException, EntidadNoEncontrada {

		if (titulo == null || titulo.isEmpty())
			throw new IllegalArgumentException("titulo: no debe ser nulo ni vacio");
		if (descripcion == null)
			throw new IllegalArgumentException("descripcion: no debe ser nulo");
		if (estado == null)
			throw new IllegalArgumentException("estado: no debe ser nulo");
		if (idVendedor == null || idVendedor.isEmpty())
			throw new IllegalArgumentException("Vendedor: debe existir en la base de datos o no ser null");
		if (categoria == null || categoria.isEmpty())
			throw new IllegalArgumentException("Categoria: no debe ser nulo ni vacio");

		if(repositorioU.findById(idVendedor).isEmpty()) {
			return "";
		}
		Producto producto = new Producto(titulo, descripcion, precio, estado, 
				servicioC.recuperarCategoria(categoria), envioDisponible, idVendedor);
		producto.setId(UUID.randomUUID().toString());
		repositorioP.save(producto).getId();

		return producto.getId();
	}
	/**
	 * Establece un lugar de recogida para un producto concreto.
	 * 
	 * Recupera el producto por su id, crea un objeto {@link LugarDeRecogida}
	 * con los datos proporcionados y actualiza el producto en el repositorio.
	 * 
	 * @param idProducto   				identificador del producto
	 * @param longitud     				coordenada de longitud del lugar
	 * @param latitud      				coordenada de latitud del lugar
	 * @param descripcion  				descripción del punto de recogida
	 * @throws RepositorioException  	si ocurre un error al acceder al repositorio
	 * @throws EntidadNoEncontrada   	si el producto no existe
	 */
	@Override
	public void establecerLugarRecogida(String idProducto, double longitud, double latitud, String descripcion)
			throws RepositorioException, EntidadNoEncontrada {
		Producto p = repositorioP.findById(idProducto).orElseThrow(() -> new EntidadNoEncontrada("Producto no encontrado"));
		p.setLugarDeRecogida(longitud, latitud, descripcion);
		modificarProducto(p);
	}

	/**
	 * Elimina un producto del repositorio a partir de su identificador.
	 * 
	 * @param id  						identificador del producto
	 * @throws RepositorioException  	si ocurre un error al eliminar el producto
	 * @throws EntidadNoEncontrada   	si el producto no existe
	 */
	@Override
	public void eliminarProducto(String id) throws RepositorioException, EntidadNoEncontrada {
		if (id == null || id.isEmpty())
			throw new IllegalArgumentException("id: no debe ser nulo ni vacio");

		Producto producto =  repositorioP.findById(id).orElseThrow(() -> new EntidadNoEncontrada("Producto no encontrado"));
		repositorioP.delete(producto);
	}

	/**
	 * Modifica el precio y/o la descripción de un producto existente.
	 * 
	 * Solo se actualizan los campos no nulos. El producto modificado se guarda
	 * nuevamente en el repositorio.
	 * 
	 * @param idProducto  				identificador del producto
	 * @param precio      				nuevo precio (puede ser nulo si no se modifica)
	 * @param descipcion  				nueva descripción (puede ser nula si no se modifica)
	 * @throws RepositorioException  	si ocurre un error en el repositorio
	 * @throws EntidadNoEncontrada   	si el producto no existe
	 */
	@Override
	public void modificarDatosProducto(String idProducto, Double precio, String descipcion)
			throws RepositorioException, EntidadNoEncontrada {
		Producto p =  repositorioP.findById(idProducto).orElseThrow(() -> new EntidadNoEncontrada("Producto no encontrado"));
		if (precio != null)
			p.setPrecio(precio);
		if (descipcion != null && !descipcion.equals(""))
			p.setDescripcion(descipcion);

		modificarProducto(p);
	}

	/**
	 * Incrementa en 1 el número de visualizaciones de un producto.
	 * 
	 * @param idProducto  				identificador del producto
	 * @throws RepositorioException  	si ocurre un error al actualizar el producto
	 * @throws EntidadNoEncontrada   	si el producto no existe
	 */
	public void modificarVisualizaciones(String idProducto) throws RepositorioException, EntidadNoEncontrada {
		Producto p =  repositorioP.findById(idProducto).orElseThrow(() -> new EntidadNoEncontrada("Producto no encontrado"));
		p.addVisualizaciones();
		modificarProducto(p);
	}

	@Override
	public Page<ProductoResumen> historialMes(int mes, int anyo, Pageable pageable) throws RepositorioException {
		Page<ProductoResumen> productos = (Page<ProductoResumen>) repositorioP.historialMes(mes, anyo, pageable)
																				.map(producto -> {
																					 ProductoResumen resumen = new ProductoResumen();
																					 resumen.setId(producto.getId());
																					 resumen.setTitulo(producto.getTitulo());
																					 return resumen;
																				 });
		return productos;
	}
	
	public Page<ProductoResumen> buscarProductosVenta(String idCategoria, String descripcion, Estado estado, Double precioMax, Pageable pageable)
			throws RepositorioException, EntidadNoEncontrada {
		
		String categoriaId = (idCategoria != null && !idCategoria.trim().isEmpty()) ? idCategoria : null;
	    
	    // Si se proporcionó un ID de categoría, comprobar que existe
	    if (categoriaId != null) {
	        try {
	            servicioC.recuperarCategoria(categoriaId); // lanza EntidadNoEncontrada si no existe
	        } catch (EntidadNoEncontrada e) {
	            // Categoría no existe → no hay productos que mostrar
	            return Page.empty(pageable);
	        }
	    }
	    
	    // Llamada al repositorio con los filtros (categoriaId puede ser null)
	    Page<Producto> page = repositorioP.buscarConFiltros(categoriaId, descripcion, estado, precioMax, pageable);
	    
	    return page.map(producto -> {
	        ProductoResumen resumen = new ProductoResumen();
	        resumen.setId(producto.getId());
	        resumen.setTitulo(producto.getTitulo());
	        // ... otros campos si los necesitas
	        return resumen;
	    });
				
	}

	/**
	 * Actualiza un producto en el repositorio.
	 * 
	 * @param p producto a modificar
	 * @throws RepositorioException  si ocurre un error al actualizar
	 * @throws EntidadNoEncontrada   si el producto no existe
	 */
	public void modificarProducto(Producto p) throws RepositorioException, EntidadNoEncontrada {
		if (p == null)
			throw new IllegalArgumentException("Producto: no debe ser nulo");
		
		repositorioP.save(p);
	}

	/**
	 * Recupera un producto por su identificador.
	 * 
	 * @param id identificador del producto
	 * @return el producto correspondiente
	 * @throws RepositorioException  si ocurre un error de acceso al repositorio
	 * @throws EntidadNoEncontrada   si el producto no existe
	 */
	@Override
	public Producto recuperarProducto(String id) throws RepositorioException, EntidadNoEncontrada {
		if (id == null || id.isEmpty())
			throw new IllegalArgumentException("id: no debe ser nulo ni vacio");
		return repositorioP.findById(id).orElseThrow(() -> new EntidadNoEncontrada("Producto no encontrado"));
	}

	/**
	 * Recupera todos los productos del repositorio.
	 * 
	 * @return lista con todos los productos existentes
	 * @throws RepositorioException si ocurre un error de acceso
	 * @throws IllegalArgumentException si la lista está vacía o es nula
	 */
	@Override
	public Page<ProductoResumen> recuperarTodosProductos(Pageable pageable) throws RepositorioException {
		 return this.repositorioP.findAll(pageable).map(producto -> {
			 ProductoResumen resumen = new ProductoResumen();
			 resumen.setId(producto.getId());
			 resumen.setTitulo(producto.getTitulo());
			 return resumen;
		 });
	}
	
	
	
	public Page<ProductoResumen> recuperarProductosPorIdVendedor(String idVendedor, Pageable pageable) throws RepositorioException{
		Page<Producto> page = repositorioP.findByIdVendedor(idVendedor, pageable);
	    return page.map(producto -> {
	        ProductoResumen resumen = new ProductoResumen();
	        resumen.setId(producto.getId());
	        resumen.setTitulo(producto.getTitulo());
	        return resumen;
	    });
	}
	
	public void eliminarProductosPorIdVendedor(String idVendedor){
		List<Producto> lista = repositorioP.findByIdVendedor(idVendedor);
		for(Producto p : lista) {
			repositorioP.deleteById(p.getId());	
		}
	}
	
	public void efectuarCompraventa(String idProducto) throws RepositorioException, EntidadNoEncontrada {
		Optional<Producto> p = repositorioP.findById(idProducto);
		p.get().setVendido(true);
		
		this.modificarProducto(p.get());
		
	}
}
