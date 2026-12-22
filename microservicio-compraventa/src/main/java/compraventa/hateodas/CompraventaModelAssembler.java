package compraventa.hateodas;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import compraventa.rest.ControladorCompraventas;
import compraventa.servicio.CompraventaResumen;

@Component
public class CompraventaModelAssembler implements RepresentationModelAssembler<CompraventaResumen, EntityModel<CompraventaResumen>>{

	@Override
    public EntityModel<CompraventaResumen> toModel(CompraventaResumen resumen) {
        return EntityModel.of(resumen,
                linkTo(methodOn(ControladorCompraventas.class).getCompraventaById(resumen.getId())).withSelfRel(),
                linkTo(methodOn(ControladorCompraventas.class).getCompras(null, resumen.getNombreComprador())).withRel("compras"),
                linkTo(methodOn(ControladorCompraventas.class).getVentas(null, resumen.getNombreVendedor())).withRel("ventas")
        );
    }

}
