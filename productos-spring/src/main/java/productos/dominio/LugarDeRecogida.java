package productos.dominio;

import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class LugarDeRecogida {
	
	private String descripcionLugar;
	@Column(nullable = true)
	private double longitud;
	@Column(nullable = true)
	private double latitud;
	/**
	 * Clase que se encarga de recoger los datos del lugar de recogida
	 */
	public LugarDeRecogida() {
		
	}
	/**
	 * Constructor con todos los parametros
	 * 
	 * @param descripcion
	 * @param longitud
	 * @param latitud
	 */
	public LugarDeRecogida(String descripcion, double longitud, double latitud) {
		
		this.descripcionLugar = descripcion;
		this.longitud = longitud;
		this.latitud = latitud;
	}
	public String getDescripcion() {
		return descripcionLugar;
	}
	public double getLongitud() {
		return longitud;
	}
	public double getLatitud() {
		return latitud;
	}
	
}
