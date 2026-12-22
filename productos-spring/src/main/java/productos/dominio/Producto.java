package productos.dominio;

import java.time.LocalDate;

import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;


@Entity
public class Producto {
	
	@Id
	private String id;
	private String titulo;
	private String descripcion;
	private double precio;
	private Estado estado;
	private LocalDate fechaPublicacion;
	@ManyToOne
	private Categoria categoria;
	private int visualizaciones;
	private boolean envioDisponible;
	@Embedded
	private LugarDeRecogida recogida;
	private String idVendedor;
	private boolean isVendido;

	/**
	 * Clase que se encarga de recoger los datos de un producto
	 * Constructor sin parametros para la creacion de la base de datos
	 */
	public Producto() {
		
	}
	/**
	 * Constructor con todos los parametros
	 * 
	 * @param titulo
	 * @param descripcion
	 * @param precio
	 * @param estado
	 * @param fechaPublicacion
	 * @param categoria
	 * @param envioDisponible
	 * @param vendedor
	 */
	public Producto(String titulo, String descripcion, double precio, Estado estado,
			Categoria categoria, boolean envioDisponible, String idVendedor) {
		super();
		this.id = null;
		this.titulo = titulo;
		this.descripcion = descripcion;
		this.precio = precio;
		this.estado = estado;
		this.fechaPublicacion = LocalDate.now();
		this.categoria = categoria;
		this.visualizaciones = 0;
		this.envioDisponible = envioDisponible;
		this.recogida = null;
		this.idVendedor = idVendedor;
		this.isVendido = false;
	}

	public String getId() {
		return id;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public double getPrecio() {
		return precio;
	}

	public Estado getEstado() {
		return estado;
	}

	public LocalDate getFechaPublicacion() {
		return fechaPublicacion;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public int getVisualizaciones() {
		return visualizaciones;
	}

	public boolean isEnvioDisponible() {
		return envioDisponible;
	}

	public LugarDeRecogida getRecogida() {
		return recogida;
	}
	/**
	 * @param lugar
	 */
	public void setLugarDeRecogida( double longitud, double latitud, String descripcion) {
		this.recogida = new LugarDeRecogida(descripcion, longitud, latitud);
	}

	public String getIdVendedor() {
		return idVendedor;
	}
	/**
	 * @param ID
	 */
	public void setId(String ID) {
		this.id = ID;
	}

	public void addVisualizaciones() {
		this.visualizaciones++;
	}
	/**
	 * @param precio
	 */
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	/**
	 * @param descripcion
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	/**
	 * @param f
	 */
	public void setFechaPublicacion(LocalDate f) {
		this.fechaPublicacion = f;
	}
	
	public void setIdVendedor(String idVendedor) {
		this.idVendedor = idVendedor;
	}
	/**
	 * Metodo que establece el estado de un producto y devuelve el producto entero
	 * @param e
	 * @return 
	 */
	public Producto setEstado(Estado e) {
		this.estado = e;
		return this;
	}
	
	public boolean isVendido() {
		return isVendido;
	}
	public void setVendido(boolean isVendido) {
		this.isVendido = isVendido;
	}

	
}
