package productos.rabbitmq;


import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class RabbitMQConfig {

	public static final String QUEUE_NAME = "productos";
	public static final String EXCHANGE_NAME = "bus";
	
	@Bean
    public TopicExchange exchange() {
        return new TopicExchange(EXCHANGE_NAME, true, false);
    }

    @Bean
    public Queue queue() {
        return new Queue(QUEUE_NAME, true); // durable
    }

    @Bean
    public Binding bindingEliminar(Queue queue, TopicExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with("bus.usuarios.usuario-eliminar");
    }

    @Bean
    public Binding bindingCrear(Queue queue, TopicExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with("bus.usuarios.usuario-creado");
    }

    @Bean
    public Binding bindingMod(Queue queue, TopicExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with("bus.usuarios.usuario-mod");
    }
    @Bean
    public Binding bindingCompraventaCreada(Queue queue, TopicExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with("bus.compraventas.compraventa-creada");
    }
}
