package productos.rest.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

import io.swagger.v3.oas.annotations.media.Schema;
import productos.dominio.Estado;
@Schema(description = "Datos para registrar un nuevo producto")
public class NuevoProductoDto {

    @Schema(description = "Título del producto", example = "iPhone 12", required = true)
    @NotBlank(message = "El título es obligatorio")
    private String titulo;

    @Schema(description = "Descripción detallada del producto", example = "Teléfono móvil en perfecto estado")
    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    @Schema(description = "Precio del producto", example = "499.99", required = true)
    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser positivo")
    private Double precio;

    @Schema(description = "Estado del producto", example = "NUEVO", required = true, allowableValues = {"NUEVO", "COMO_NUEVO", "BUEN_ESTADO", "ACEPTABLE", "PARA_PIEZAS_O_REPARAR"})
    @NotNull(message = "El estado es obligatorio")
    private Estado estado;  // o tipo Estado si es enum

    @Schema(description = "Identificador de la categoría a la que pertenece", example = "123", required = true)
    @NotBlank(message = "La categoría es obligatoria")
    private String categoria;

    @Schema(description = "Indica si el producto puede enviarse a domicilio",  required = true)
    @NotNull(message = "El indicador de envío disponible es obligatorio")
    private Boolean envioDisponible;

    @Schema(description = "Identificador del vendedor (usuario)", example = "456", required = true)
    @NotBlank(message = "El id del vendedor es obligatorio")
    private String idVendedor;
    
	public NuevoProductoDto() {
		
	}
	
	public NuevoProductoDto(String titulo, String descripcion, double precio, Estado estado, String categoria,
			boolean envioDisponible, String idVendedor) {
		super();
		this.titulo = titulo;
		this.descripcion = descripcion;
		this.precio = precio;
		this.estado = estado;
		this.categoria = categoria;
		this.envioDisponible = envioDisponible;
		this.idVendedor = idVendedor;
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

	public String getCategoria() {
		return categoria;
	}

	public boolean isEnvioDisponible() {
		return envioDisponible;
	}

	public String getIdVendedor() {
		return idVendedor;
	}
	
	

}
