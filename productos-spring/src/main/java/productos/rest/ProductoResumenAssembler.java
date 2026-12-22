package productos.rest;


import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;

import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import productos.servicios.ProductoResumen;

@Component
public class ProductoResumenAssembler implements RepresentationModelAssembler<ProductoResumen, EntityModel<ProductoResumen>>{

	@Override
	public EntityModel<ProductoResumen> toModel(ProductoResumen productoResumen) {
    	try {
    		
	        EntityModel<ProductoResumen> resultado = EntityModel.of(productoResumen, 
	                linkTo(methodOn(ControladorProductos.class).getProductoById(productoResumen.getId())).withSelfRel());
	        return resultado;
	    } 
    	catch(Exception e) {
	    	return  EntityModel.of(productoResumen);
	    }
    }

}
