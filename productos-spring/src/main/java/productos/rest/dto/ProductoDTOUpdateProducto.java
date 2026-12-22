package productos.rest.dto;

import javax.validation.constraints.NotBlank;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Datos para modificar un producto (precio y/o descripción)")
public class ProductoDTOUpdateProducto {

    @Schema(description = "ID del producto a actualizar", required = true, example = "abc")
    @NotBlank(message = "El id del producto es obligatorio")
    private String id;

    @Schema(description = "Nuevo precio (opcional)", example = "450.00")
    private String precio;  // lo manejas como String luego parseas a Double

    @Schema(description = "Nueva descripción (opcional)", example = "Teléfono con funda incluida")
    private String descripcion;
	public ProductoDTOUpdateProducto(String id, String precio, String descripcion) {
		this.id = id;
		this.precio = precio;
		this.descripcion = descripcion;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getPrecio() {
		return precio;
	}
	public void setPrecio(String precio) {
		this.precio = precio;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
}
