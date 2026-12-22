package productos.adaptadores;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import productos.rabbitmq.RabbitMQConfig;
import productos.servicios.IServicioProducto;
import productos.servicios.IServicioUsuario;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class UsuarioEventConsumer {

	private static final Logger logger = LoggerFactory.getLogger(UsuarioEventConsumer.class);
    private final IServicioUsuario usuarioService;
    private final IServicioProducto productoService;
    private final ObjectMapper objectMapper;

    public UsuarioEventConsumer(IServicioUsuario usuarioService, IServicioProducto productoService, ObjectMapper objectMapper) {
		this.usuarioService = usuarioService;
        this.objectMapper = objectMapper;
        this.productoService = productoService;
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void handle(String mensajeJson) {
    	try {
            JsonNode root = objectMapper.readTree(mensajeJson);
            String tipo = root.get("tipo").asText();
            String id = root.get("id").asText();

            switch (tipo) {
                case "usuario-creado":
                    String email = root.get("email").asText();
                    String nombre = root.get("nombre").asText();
                    String apellidos = root.get("apellidos").asText();
                    logger.info("Evento de creacion de usuario recibido. Nombre de usuario: {}", nombre);
                    usuarioService.registrarUsuario(id, email, nombre, apellidos);
                    break;
                case "usuario-mod":
                    String nombreMod = root.get("nombre").asText();
                    String apellidosMod = root.get("apellidos").asText();
                    logger.info("Evento de modificacion de usuario recibido. Nombre de usuario: {}", nombreMod);
                    usuarioService.modificarUsuario(id, nombreMod, apellidosMod);
                    break;
                case "usuario-eliminar":
                	usuarioService.eliminarUsuario(id);
                	logger.info("Evento de eliminación de usuario recibido. ID de usuario: {}", id);
                    break;
                case "compraventa-creada":
                	String idProducto = root.get("idProducto").asText();
                	logger.info("Evento de compraventa recibido. ID de producto: {}", idProducto);
                	productoService.efectuarCompraventa(idProducto);
                	
                	break;
                default:
                    logger.warn("Tipo de evento desconocido: {}", tipo);
            }
        } catch (Exception e) {
            logger.error("Error al procesar evento de usuario", e);
        }
    }
    
}