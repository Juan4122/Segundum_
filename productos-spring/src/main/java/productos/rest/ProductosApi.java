package productos.rest;

import org.springframework.data.domain.Pageable;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import productos.rest.dto.*;
import productos.servicios.ProductoResumen;
import repositorio.EntidadNoEncontrada;
import repositorio.RepositorioException;

import javax.validation.Valid;

@Tag(name = "Productos", description = "API para la gestión de productos")
public interface ProductosApi {

    @Operation(summary = "Crear producto", description = "Registra un nuevo producto en el sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Producto creado exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PostMapping
    ResponseEntity<String> createProducto(@Valid @RequestBody NuevoProductoDto nuevoProducto) throws Exception;

    @Operation(summary = "Listar productos paginados", description = "Obtiene una página con todos los productos (resumen)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Página de productos")
    })
    @GetMapping
    PagedModel<EntityModel<ProductoResumen>> getProductosPaginado(Pageable paginacion) throws Exception;

    @Operation(summary = "Obtener producto por ID", description = "Devuelve el detalle completo de un producto")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Producto encontrado"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @GetMapping("/productosporID/{id}")
    EntityModel<ProductoDto> getProductoById(@Parameter(description = "ID del producto") @PathVariable String id) throws Exception;

    @Operation(summary = "Historial de productos por mes", description = "Lista los productos publicados en un mes y año específicos, ordenados por visualizaciones")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Página de productos del mes")
    })
    @PostMapping("/historialProductosMes")
    PagedModel<EntityModel<ProductoResumen>> getHistorialMes(@Valid @RequestBody ProductoDTOHistorialMes historial, Pageable paginacion) throws Exception;

    @Operation(summary = "Buscar productos en venta", description = "Filtra productos por categoría, descripción, estado y precio máximo")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Página de productos que cumplen los filtros")
    })
    @PostMapping("/productosEnVenta")
    PagedModel<EntityModel<ProductoResumen>> getProductosEnVenta(@RequestBody ProductoDTOGetProductosVenta productos, Pageable pageable) throws Exception;

    @Operation(summary = "Actualizar producto", description = "Modifica precio y/o descripción de un producto")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Actualización exitosa (sin contenido)"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @PatchMapping("/updateProducto")
    ResponseEntity<Void> updateProducto(@Valid @RequestBody ProductoDTOUpdateProducto producto) throws Exception;

    @Operation(summary = "Establecer lugar de recogida", description = "Asigna coordenadas y descripción a un producto")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Lugar de recogida actualizado"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @PatchMapping("/establecerLugarRecogida")
    ResponseEntity<Void> setLugarDeRecogida(@Valid @RequestBody LugarDeRecogidaDTO lugarDeRecogida) throws Exception;

    @Operation(summary = "Eliminar producto", description = "Borra un producto del sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Producto eliminado"),
        @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @DeleteMapping("/delete/{id}")
    ResponseEntity<Void> eliminarProducto(@Parameter(description = "ID del producto a eliminar") @PathVariable("id") String id) throws RepositorioException, EntidadNoEncontrada;

    @Operation(summary = "Productos por vendedor", description = "Lista los productos de un vendedor específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Página de productos del vendedor")
    })
    @GetMapping("/productosPorIdVendedor/{id}")
    PagedModel<EntityModel<ProductoResumen>> getProductosPorIdVendedor(@Parameter(description = "ID del vendedor") @PathVariable("id") String id, Pageable pageable) throws RepositorioException, EntidadNoEncontrada;

    @Operation(summary = "Ping", description = "Endpoint de verificación de salud")
    @GetMapping("/ping")
    ResponseEntity<String> ping();
}