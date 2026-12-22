package productos.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Criterios de búsqueda de productos a la venta")
public class ProductoDTOGetProductosVenta {

    @Schema(description = "ID de la categoría (opcional)", example = "cat-789")
    private String idCategoria;

    @Schema(description = "Texto de búsqueda en la descripción (opcional)", example = "móvil")
    private String descripcion;

    @Schema(description = "Estado del producto (opcional)", example = "NUEVO", allowableValues = {"NUEVO", "COMO_NUEVO", "BUEN_ESTADO", "ACEPTABLE", "PARA_PIEZAS_O_REPARAR"})
    private String estado;

    @Schema(description = "Precio máximo (opcional)", example = "1000.00")
    private Double precioMax;

	public ProductoDTOGetProductosVenta(String idCategoria, String descripcion, String estado, Double precioMax) {
		this.idCategoria = idCategoria;
		this.descripcion = descripcion;
		this.estado = estado;
		this.precioMax = precioMax;
	}

	public String getIdCategoria() {
		return idCategoria;
	}

	public void setIdCategoria(String idCategoria) {
		this.idCategoria = idCategoria;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public Double getPrecioMax() {
		return precioMax;
	}

	public void setPrecioMax(Double precioMax) {
		this.precioMax = precioMax;
	}
	
	
}
