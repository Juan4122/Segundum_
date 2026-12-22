package compraventa.servicio;

public class CompraventaResumen {
	private String id;
	private String tituloProducto;
	private double precio;
	private String nombreComprador;
	private String nombreVendedor;
	
	public CompraventaResumen(String id, String tituloProducto, double precio, String nombreComprador, String nombreVendedor) {
		this.id = id;
		this.tituloProducto = tituloProducto;
		this.precio = precio;
		this.nombreComprador = nombreComprador;
		this.nombreVendedor = nombreVendedor;
	}

	public String getTituloProducto() {
		return tituloProducto;
	}

	public void setTituloProducto(String tituloProducto) {
		this.tituloProducto = tituloProducto;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public String getNombreComprador() {
		return nombreComprador;
	}

	public void setNombreComprador(String nombreComprador) {
		this.nombreComprador = nombreComprador;
	}

	public String getNombreVendedor() {
		return nombreVendedor;
	}

	public void setNombreVendedor(String nombreVendedor) {
		this.nombreVendedor = nombreVendedor;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	
	
	
}
