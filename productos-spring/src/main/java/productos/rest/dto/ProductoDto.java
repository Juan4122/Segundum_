package productos.rest.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import productos.dominio.Categoria;
import productos.dominio.Estado;
import productos.dominio.LugarDeRecogida;
import productos.dominio.Producto;

@Schema(description = "Detalle completo de un producto")
public class ProductoDto {

	private String id;
	private String titulo;
	private String descripcion;
	private double precio;
	private Estado estado;
	private String fechaPublicacion;
	private Categoria categoria;
	private int visualizaciones;
	private boolean envioDisponible;
	private LugarDeRecogida recogida;
	private String idVendedor;
	private boolean isVendido;
	
	
	public ProductoDto() {
		
	}
	
	public ProductoDto(String id, String titulo, String descripcion, double precio, Estado estado,
			String fechaPublicacion, Categoria categoria, int visualizaciones, boolean envioDisponible,
			LugarDeRecogida recogida, String idVendedor, boolean isVendido) {
		
		this.id = id;
		this.titulo = titulo;
		this.descripcion = descripcion;
		this.precio = precio;
		this.estado = estado;
		this.fechaPublicacion = fechaPublicacion;
		this.categoria = categoria;
		this.visualizaciones = visualizaciones;
		this.envioDisponible = envioDisponible;
		this.recogida = recogida;
		this.idVendedor = idVendedor;
		this.isVendido = isVendido;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public Estado getEstado() {
		return estado;
	}

	public void setEstado(Estado estado) {
		this.estado = estado;
	}

	public String getFechaPublicacion() {
		return fechaPublicacion;
	}

	public void setFechaPublicacion(String fechaPublicacion) {
		this.fechaPublicacion = fechaPublicacion;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public int getVisualizaciones() {
		return visualizaciones;
	}

	public void setVisualizaciones(int visualizaciones) {
		this.visualizaciones = visualizaciones;
	}

	public boolean isEnvioDisponible() {
		return envioDisponible;
	}

	public void setEnvioDisponible(boolean envioDisponible) {
		this.envioDisponible = envioDisponible;
	}

	public LugarDeRecogida getRecogida() {
		return recogida;
	}

	public void setRecogida(LugarDeRecogida recogida) {
		this.recogida = recogida;
	}

	public String getIdVendedor() {
		return idVendedor;
	}

	public void setIdVendedor(String idVendedor) {
		this.idVendedor = idVendedor;
	}
	
	public boolean isVendido() {
		return isVendido;
	}

	public void setVendido(boolean isVendido) {
		this.isVendido = isVendido;
	}

	public static ProductoDto fromEntity(Producto producto) {
		return new ProductoDto(producto.getId(), producto.getTitulo(), producto.getDescripcion(), producto.getPrecio(), 
				producto.getEstado(), producto.getFechaPublicacion().toString(), producto.getCategoria(), producto.getVisualizaciones(), 
				producto.isEnvioDisponible(), producto.getRecogida(), producto.getIdVendedor(), producto.isVendido());
	}
}
