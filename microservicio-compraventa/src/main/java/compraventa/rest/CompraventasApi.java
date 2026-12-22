package compraventa.rest;

import compraventa.dto.CompraVentaDTO;
import compraventa.servicio.CompraventaResumen;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.io.IOException;

@Tag(name = "Compraventas", description = "API para la gestión de compraventas de productos")
public interface CompraventasApi {

    @Operation(summary = "Crear una compraventa", description = "Registra una transacción de compra entre un comprador y un vendedor para un producto")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Compraventa creada exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos en la petición"),
        @ApiResponse(responseCode = "409", description = "Conflicto: el producto ya está vendido o no está disponible")
    })
    @PostMapping
    ResponseEntity<Void> createCompraventa(@Valid @RequestBody CompraVentaDTO nuevaCompraventa) throws IOException;

    @Operation(summary = "Listar compras de un usuario", description = "Obtiene todas las compras realizadas por un usuario (paginado)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Página de compras obtenida correctamente"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @GetMapping("compras/{idComprador}")
    PagedModel<EntityModel<CompraventaResumen>> getCompras(
            @Parameter(hidden = true) Pageable pageable,
            @Parameter(description = "Identificador del comprador", example = "user123", required = true) 
            @PathVariable String idComprador);

    @Operation(summary = "Listar ventas de un usuario", description = "Obtiene todas las ventas realizadas por un usuario (paginado)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Página de ventas obtenida correctamente"),
        @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @GetMapping("ventas/{idVendedor}")
    PagedModel<EntityModel<CompraventaResumen>> getVentas(
            @Parameter(hidden = true) Pageable pageable,
            @Parameter(description = "Identificador del vendedor", example = "vendedor456", required = true) 
            @PathVariable String idVendedor);

    @Operation(summary = "Buscar compraventas entre dos usuarios", description = "Lista las compraventas en las que un comprador y un vendedor han participado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Página de compraventas obtenida correctamente"),
        @ApiResponse(responseCode = "400", description = "Faltan parámetros obligatorios")
    })
    @GetMapping("/{idComprador}")
    PagedModel<EntityModel<CompraventaResumen>> getCompraVentas(
            @Parameter(description = "Identificador del comprador", example = "comprador123", required = true) 
            @PathVariable String idComprador,
            @Parameter(description = "Identificador del vendedor", example = "vendedor456", required = true) 
            @RequestParam String idVendedor,
            @Parameter(hidden = true) Pageable pageable);

    @Operation(summary = "Obtener una compraventa por su ID", description = "Devuelve los detalles completos de una compraventa específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Compraventa encontrada"),
        @ApiResponse(responseCode = "404", description = "Compraventa no encontrada")
    })
    @GetMapping("/detalle/{id}")
    EntityModel<CompraventaResumen> getCompraventaById(
            @Parameter(description = "Identificador de la compraventa", example = "compra-789", required = true) 
            @PathVariable String id);
}