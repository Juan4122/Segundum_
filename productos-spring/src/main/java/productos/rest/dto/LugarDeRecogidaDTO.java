package productos.rest.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Datos para establecer un lugar de recogida de un producto")
public class LugarDeRecogidaDTO {

    @Schema(description = "Identificador del producto al que se asignará el lugar de recogida", 
            example = "12345", required = true)
    @NotBlank(message = "El id del producto es obligatorio")
    private String id;

    @Schema(description = "Descripción del punto de recogida (dirección, punto de referencia, etc.)", 
            example = "Estación de tren, andén 2")
    private String descripcionLugar;

    @Schema(description = "Coordenada de longitud del lugar de recogida", 
            example = "-3.7038", required = true)
    @NotNull(message = "La longitud del lugar de recogida es obligatoria")
    private double longitud;

    @Schema(description = "Coordenada de latitud del lugar de recogida", 
            example = "40.4168", required = true)
    @NotNull(message = "La latitud del lugar de recogida es obligatoria")
    private double latitud;

    // Constructor vacío
    public LugarDeRecogidaDTO() {
    }

    // Constructor con parámetros
    public LugarDeRecogidaDTO(String id, String descripcionLugar, double longitud, double latitud) {
        this.id = id;
        this.descripcionLugar = descripcionLugar;
        this.longitud = longitud;
        this.latitud = latitud;
    }

    // Getters
    public String getDescripcionLugar() {
        return descripcionLugar;
    }

    public double getLongitud() {
        return longitud;
    }

    public double getLatitud() {
        return latitud;
    }

    public String getId() {
        return id;
    }

    // Opcional: si necesitas setters para completar la funcionalidad, añádelos aquí
}