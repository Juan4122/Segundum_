package compraventa.dominio;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "compraventas")
public class CompraVenta {

	@Id
	private String id;
	private String idProducto;
	private String titulo;
	private double precio;
	private String recogida;
	private String idVendedor;
	private String nombreVendedor;
	private String idComprador;
	private String nombreComprador;
	private LocalDateTime fechaHora;
	
	public CompraVenta() {};
	
	public CompraVenta(Producto producto, Usuario vendedor, Usuario comprador) {
		this.idProducto=producto.getId();
		this.titulo = producto.getTitulo();
		this.precio = producto.getPrecio();
		this.recogida = "";
		this.nombreVendedor = vendedor.getNombre();
		this.idVendedor = vendedor.getId();
		this.idComprador = comprador.getId();
		this.nombreComprador = comprador.getNombre();
		
		//Resto de cosas
		
		this.fechaHora = LocalDateTime.now();
	}

	//Id de compraventa
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}

	//Datos de producto
	public String getIdProducto() {
		return idProducto;
	}
	public void setIdProducto(String idProducto) {
		this.idProducto = idProducto;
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

	public String getRecogida() {
		return recogida;
	}
	public void setRecogida(String recogida) {
		this.recogida = recogida;
	}

	//Datos de vendedor
	public String getIdVendedor() {
		return idVendedor;
	}
	public void setIdVendedor(String idVendedor) {
		this.idVendedor = idVendedor;
	}

	public String getNombreVendedor() {
		return nombreVendedor;
	}
	public void setNombreVendedor(String nombreVendedor) {
		this.nombreVendedor = nombreVendedor;
	}

	//Datos de comprador 
	public String getIdComprador() {
		return idComprador;
	}
	public void setIdComprador(String idComprador) {
		this.idComprador = idComprador;
	}

	public String getNombreComprador() {
		return nombreComprador;
	}
	public void setNombreComprador(String nombreComprador) {
		this.nombreComprador = nombreComprador;
	}
	
	//Fecha y hora
	public LocalDateTime getFechaHora() {
		return fechaHora;
	}
	public void setFechaHora(LocalDateTime fechaHora) {
		this.fechaHora = fechaHora;
	}
	
}
