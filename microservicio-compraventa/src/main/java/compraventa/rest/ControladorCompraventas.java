package compraventa.rest;

import java.io.IOException;
import java.net.URI;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import compraventa.dto.CompraVentaDTO;
import compraventa.hateodas.CompraventaModelAssembler;
import compraventa.servicio.CompraventaResumen;
import compraventa.servicio.IServicioCompraventas;

@RestController
@RequestMapping("/compraventas")
public class ControladorCompraventas implements CompraventasApi{

	private IServicioCompraventas servicio;
	
	@Autowired
	private CompraventaModelAssembler compraventaAssembler;
	@Autowired
	private PagedResourcesAssembler<CompraventaResumen> pagedResourcesAssembler;
	
	@Autowired
	public ControladorCompraventas(IServicioCompraventas servicio) {
		this.servicio = servicio;
	}
	
	@PostMapping
	public ResponseEntity<Void> createCompraventa(@Valid @RequestBody CompraVentaDTO nuevaCompraventa) throws IOException {
		String id = servicio.efectuarCompraventa(nuevaCompraventa.getIdProducto(), nuevaCompraventa.getIdComprador(), 
				nuevaCompraventa.getIdVendedor());
		if(id.equals("")) {
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}
		URI nuevaURL = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(id).toUri();
		return ResponseEntity.created(nuevaURL).build();
	}
	
	@GetMapping("compras/{idComprador}")
	public PagedModel<EntityModel<CompraventaResumen>> getCompras(Pageable pageable, @PathVariable String idComprador) {
		 Page<CompraventaResumen> resultado = this.servicio.recuperarCompras(idComprador, pageable);
		 return pagedResourcesAssembler.toModel(resultado, compraventaAssembler);
	}
	
	@GetMapping("ventas/{idVendedor}")
	public PagedModel<EntityModel<CompraventaResumen>> getVentas(Pageable pageable, @PathVariable String idVendedor) {
		 Page<CompraventaResumen> resultado = this.servicio.recuperarVentas(idVendedor, pageable);
		 return pagedResourcesAssembler.toModel(resultado, compraventaAssembler);
	}
	
	@GetMapping("/{idComprador}")
	public PagedModel<EntityModel<CompraventaResumen>> getCompraVentas(@PathVariable String idComprador, @RequestParam String idVendedor, Pageable pageable) {
		 Page<CompraventaResumen> resultado = this.servicio.recuperarCompraventas(idComprador, idVendedor, pageable);
		 return pagedResourcesAssembler.toModel(resultado, compraventaAssembler);
	}
	
	@GetMapping("/detalle/{id}")
	public EntityModel<CompraventaResumen> getCompraventaById(@PathVariable String id) {
	    CompraventaResumen resumen = servicio.recuperarCompraventaPorId(id);
	    return new CompraventaModelAssembler().toModel(resumen);
	}


}
