package compraventa.dominio;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Producto {
	private String id;
	private String titulo;
	private double precio;
	private boolean envioDisponible;
	private boolean isVendido;
	
	public Producto() {};
	
	public Producto(String id, String titulo, double precio,boolean envioDisponible, boolean isVendido) {
		this.id = id;
		this.titulo = titulo;
		this.precio = precio;
		this.envioDisponible = envioDisponible;
	}

	public String getId() {
		return id;
	}

	public void setId(String idProducto) {
		this.id = idProducto;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public boolean isEnvioDisponible() {
		return envioDisponible;
	}

	public void setEnvioDisponible(boolean envioDisponible) {
		this.envioDisponible = envioDisponible;
	}

	public boolean isVendido() {
		return isVendido;
	}

	public void setVendido(boolean isVendido) {
		this.isVendido = isVendido;
	}
	
	
}
