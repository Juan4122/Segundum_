package productos.rest;

import java.net.URI;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import productos.dominio.Estado;
import productos.dominio.Producto;
import productos.rest.dto.LugarDeRecogidaDTO;
import productos.rest.dto.NuevoProductoDto;
import productos.rest.dto.ProductoDTOGetProductosVenta;
import productos.rest.dto.ProductoDTOHistorialMes;
import productos.rest.dto.ProductoDTOUpdateProducto;
import productos.rest.dto.ProductoDto;
import productos.servicios.IServicioProducto;
import productos.servicios.ProductoResumen;
import repositorio.EntidadNoEncontrada;
import repositorio.RepositorioException;

@RestController
@RequestMapping("productos")
public class ControladorProductos implements ProductosApi{
	
	private IServicioProducto servicio;
	
	@Autowired
	private PagedResourcesAssembler<ProductoResumen> pagedResourcesAssembler;
	
	@Autowired
	private ProductoResumenAssembler productoResumenAssembler;
	
	@Autowired
	public ControladorProductos(IServicioProducto servicio) {
		this.servicio = servicio;
	}
	
	@PostMapping
	public ResponseEntity<String> createProducto(@Valid @RequestBody NuevoProductoDto nuevoProducto) throws Exception{
		
		String id = this.servicio.registrarProducto(nuevoProducto.getTitulo(), nuevoProducto.getDescripcion(), 
				nuevoProducto.getPrecio(), nuevoProducto.getEstado(), nuevoProducto.getCategoria(), 
				nuevoProducto.isEnvioDisponible(), nuevoProducto.getIdVendedor());
		if(id.equals("")) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("El id del vendedor no existe");
		}
		URI nuevaURL = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(id).toUri();
		return ResponseEntity.created(nuevaURL).build();
	}
	
	@GetMapping
	public PagedModel<EntityModel<ProductoResumen>> getProductosPaginado(Pageable paginacion) throws Exception {		 
		 Page<ProductoResumen> resultado = this.servicio.recuperarTodosProductos(paginacion);
		 return this.pagedResourcesAssembler.toModel(resultado, productoResumenAssembler);
	}
	
	@GetMapping("/{id}")
	public EntityModel<ProductoDto> getProductoById(@PathVariable String id) throws Exception{
		
		Producto producto = this.servicio.recuperarProducto(id);
		ProductoDto p = ProductoDto.fromEntity(producto);
		
		EntityModel<ProductoDto> model = EntityModel.of(p);
		model.add(
				 WebMvcLinkBuilder.linkTo(
						 WebMvcLinkBuilder
						 	.methodOn(ControladorProductos.class)
						 	.getProductoById(id))
					 .withSelfRel());
		servicio.modificarVisualizaciones(producto.getId());
		return model;
	}
	
	@PostMapping("/historialProductosMes")
	public PagedModel<EntityModel<ProductoResumen>> getHistorialMes(@Valid @RequestBody ProductoDTOHistorialMes historial, Pageable paginacion) throws Exception{

	    Page<ProductoResumen> page = this.servicio.historialMes(historial.getMes(), historial.getAnyo(), paginacion);
	    return pagedResourcesAssembler.toModel(page);
	}
	
	@PostMapping("/productosEnVenta")
	public PagedModel<EntityModel<ProductoResumen>> getProductosEnVenta(@RequestBody ProductoDTOGetProductosVenta productos, Pageable pageable) throws Exception{
	    Page<ProductoResumen> page = this.servicio.buscarProductosVenta(productos.getIdCategoria(), 
	    		productos.getDescripcion(), Estado.valueOf(productos.getEstado()), productos.getPrecioMax(), pageable);
	    return pagedResourcesAssembler.toModel(page);
	}
	
	@PatchMapping("/updateProducto")
	public ResponseEntity<Void> updateProducto(@Valid @RequestBody ProductoDTOUpdateProducto producto) throws Exception{
		this.servicio.modificarDatosProducto(producto.getId(), Double.parseDouble(producto.getPrecio()), producto.getDescripcion());
		
		return ResponseEntity.noContent().build();
	}
	
	@PatchMapping("/establecerLugarRecogida")
	public ResponseEntity<Void> setLugarDeRecogida(@Valid @RequestBody LugarDeRecogidaDTO lugarDeRecogida) throws Exception{
		this.servicio.establecerLugarRecogida(lugarDeRecogida.getId(), lugarDeRecogida.getLongitud(), 
				lugarDeRecogida.getLatitud(), lugarDeRecogida.getDescripcionLugar());

		return ResponseEntity.noContent().build();
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> eliminarProducto(@PathVariable("id") String eliminar) throws RepositorioException, EntidadNoEncontrada{
		this.servicio.eliminarProducto(eliminar);
		return ResponseEntity.ok().build();
	}
	
	@GetMapping("productosPorIdVendedor/{id}")
	public PagedModel<EntityModel<ProductoResumen>> getProductosPorIdVendedor(@PathVariable("id") String id, Pageable pageable) throws RepositorioException, EntidadNoEncontrada{
		Page<ProductoResumen> page = this.servicio.recuperarProductosPorIdVendedor(id, pageable);
	    return pagedResourcesAssembler.toModel(page);
		
	}
	
	@GetMapping("/ping")
	public ResponseEntity<String> ping(){
		return ResponseEntity.ok("FUNCIONA");
	}
	
}
