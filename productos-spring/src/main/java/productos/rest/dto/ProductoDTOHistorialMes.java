package productos.rest.dto;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Parámetros para obtener el historial de productos del mes")
public class ProductoDTOHistorialMes {

    @Schema(description = "Mes (1-12)", example = "5", required = true, minimum = "1", maximum = "12")
    @NotNull(message = "El mes es obligatorio")
    @Min(1)
    @Max(12)
    private Integer mes;

    @Schema(description = "Año", example = "2025", required = true, minimum = "2000", maximum = "2100")
    @NotNull(message = "El año es obligatorio")
    @Min(2000)
    private Integer anyo;
	
	
	
	public ProductoDTOHistorialMes() {}

	public ProductoDTOHistorialMes(int mes, int anyo) {
		this.mes = mes;
		this.anyo = anyo;
	}

	public int getMes() {
		return mes;
	}

	public void setMes(int mes) {
		this.mes = mes;
	}

	public int getAnyo() {
		return anyo;
	}

	public void setAnyo(int anyo) {
		this.anyo = anyo;
	}
	
	
}
