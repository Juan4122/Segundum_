package compraventa.eventos;

public class CompraventaCreadaEvent extends Evento{

    private String idProducto;   
    private String idComprador;  
    private String idVendedor;
    
    
    
    public CompraventaCreadaEvent(String id, String idProducto, String idComprador, String idVendedor) {
		super(id, "compraventa-creada");
		this.idProducto = idProducto;
		this.idComprador = idComprador;
		this.idVendedor = idVendedor;
	}


	public String getIdProducto() {
		return idProducto;
	}


	public void setIdProducto(String idProducto) {
		this.idProducto = idProducto;
	}


	public String getIdComprador() {
		return idComprador;
	}


	public void setIdComprador(String idComprador) {
		this.idComprador = idComprador;
	}


	public String getIdVendedor() {
		return idVendedor;
	}


	public void setIdVendedor(String idVendedor) {
		this.idVendedor = idVendedor;
	}
    
}
