package compraventa.dto;

import javax.validation.constraints.NotBlank;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO para la creación de una compraventa (transferencia de producto entre comprador y vendedor)")
public class CompraVentaDTO {

    @Schema(description = "Identificador único del producto que se vende", 
            example = "prod-abc123", 
            required = true)
    @NotBlank(message = "El id del producto es obligatorio")
    public String idProducto;

    @Schema(description = "Identificador del usuario comprador", 
            example = "user-456", 
            required = true)
    @NotBlank(message = "El id del comprador es obligatorio")
    public String idComprador;

    @Schema(description = "Identificador del usuario vendedor", 
            example = "user-789", 
            required = true)
    @NotBlank(message = "El id del vendedor es obligatorio")
    public String idVendedor;

    public CompraVentaDTO() {
    }

    public CompraVentaDTO(String idProducto, String idComprador, String idVendedor) {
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