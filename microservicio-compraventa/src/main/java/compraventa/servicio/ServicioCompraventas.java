package compraventa.servicio;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import compraventa.dominio.CompraVenta;
import compraventa.dominio.Producto;
import compraventa.dominio.Usuario;
import compraventa.eventos.CompraventaCreadaEvent;
import compraventa.repositorio.RepositorioCompraventasMongo;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;
import retrofit2.converter.jaxb.JaxbConverterFactory;

@Service
public class ServicioCompraventas implements IServicioCompraventas{
	
	private final RepositorioCompraventasMongo repositorioCV;
	
    // URLs de los otros microservicios
    private static final String PRODUCTOS_URL = "http://productos:8080/";
    private static final String USUARIOS_URL  = "http://usuarios:8080/";
    private static Retrofit retrofitU;
    private static Retrofit retrofitP;
    private SegundumRestProducto serviceP;
    private SegundumRestUsuario serviceU;
    
    @Autowired
    private RabbitTemplate rabbitTemplate;
    
    public ServicioCompraventas(RepositorioCompraventasMongo repositorioCV) {
        this.repositorioCV = repositorioCV;
    	retrofitU = new Retrofit.Builder()
    			.baseUrl(USUARIOS_URL)
    			.addConverterFactory(JaxbConverterFactory.create())
    			.addConverterFactory(JacksonConverterFactory.create())
    			.build();
    	serviceU = retrofitU.create(SegundumRestUsuario.class);
    	retrofitP = new Retrofit.Builder()
    			.baseUrl(PRODUCTOS_URL)
    			.addConverterFactory(JaxbConverterFactory.create())
    			.addConverterFactory(JacksonConverterFactory.create())
    			.build();
    	serviceP = retrofitP.create(SegundumRestProducto.class);
    }

	public String efectuarCompraventa(String idProducto, String idComprador, String idVendedor) throws IOException {
		Usuario comprador = serviceU.getNombreUsuario(idComprador).execute().body();
		Usuario vendedor = serviceU.getNombreUsuario(idVendedor).execute().body();
		Producto producto = serviceP.getNombreProducto(idProducto).execute().body();
		
		if(producto.isVendido()) {
			return "";
		}
		
		CompraVenta cv = new CompraVenta(producto, vendedor, comprador);
		
		String id = repositorioCV.save(cv).getId();
		
		CompraventaCreadaEvent evento = new CompraventaCreadaEvent(id, idProducto, idComprador, idVendedor);
		
		rabbitTemplate.convertAndSend("bus", "bus.compraventas.compraventa-creada", evento);
		
		return id;
	}

	public Page<CompraventaResumen> recuperarCompras(String idUsuario, Pageable pageable) {
	    Page<CompraVenta> page = repositorioCV.findAll(pageable);
	    List<CompraventaResumen> resumenes = page.getContent().stream()
	        .filter(cv -> cv.getIdComprador().equals(idUsuario))
	        .map(cv -> new CompraventaResumen(cv.getId(),cv.getTitulo(), cv.getPrecio(), cv.getNombreComprador(), cv.getNombreVendedor()))
	        .collect(Collectors.toList());
	    return new PageImpl<>(resumenes, pageable, resumenes.size());
	}

	public Page<CompraventaResumen> recuperarVentas(String idUsuario, Pageable pageable) {
	    Page<CompraVenta> page = repositorioCV.findAll(pageable);
	    List<CompraventaResumen> resumenes = page.getContent().stream()
	        .filter(cv -> cv.getIdVendedor().equals(idUsuario))
	        .map(cv -> new CompraventaResumen(cv.getId(),cv.getTitulo(), cv.getPrecio(), cv.getNombreComprador(), cv.getNombreVendedor()))
	        .collect(Collectors.toList());
	    return new PageImpl<>(resumenes, pageable, resumenes.size());
	}

	public Page<CompraventaResumen> recuperarCompraventas(String idComprador, String idVendedor, Pageable pageable) {
	    Page<CompraVenta> page = repositorioCV.findByIdCompradorAndIdVendedor(idComprador, idVendedor, pageable);
	    return page.map(cv -> new CompraventaResumen(cv.getId(),cv.getTitulo(), cv.getPrecio(), cv.getNombreComprador(), cv.getNombreVendedor()));
	}

	@Override
	public CompraventaResumen recuperarCompraventaPorId(String id) {
		CompraVenta cv = repositorioCV.findById(id).orElseThrow(() -> new RuntimeException("No encontrada"));
		
		return new CompraventaResumen(cv.getId(), cv.getIdProducto(), cv.getPrecio(), cv.getIdComprador(), cv.getIdVendedor());
	}

}
