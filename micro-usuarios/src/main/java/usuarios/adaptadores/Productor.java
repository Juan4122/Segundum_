package usuarios.adaptadores;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

import com.google.gson.Gson;
import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

import usuarios.eventos.Evento;
import usuarios.puertos.PublicadorEventos;

public class Productor implements PublicadorEventos {
	private final String exchangeName = "bus";
    private Connection connection;
    private Channel channel;
    private final Gson gson = new Gson();
    private boolean inicializado = false;

    // Inicialización diferida con reintentos internos
    private synchronized void init() throws IOException {
        if (inicializado && channel != null && channel.isOpen()) {
            return;
        }
        try {
            String uri = System.getenv("RABBITMQ_URI");
            if (uri == null || uri.isEmpty()) {
                throw new IllegalStateException("Falta RABBITMQ_URI");
            }
            ConnectionFactory factory = new ConnectionFactory();
            factory.setUri(uri);
            // Habilitar recuperación automática (reintentará con backoff)
            factory.setAutomaticRecoveryEnabled(true);
            factory.setNetworkRecoveryInterval(5000); // reintento cada 5 segundos
            factory.setTopologyRecoveryEnabled(true);
            
            this.connection = factory.newConnection();
            this.channel = connection.createChannel();
            channel.exchangeDeclare(exchangeName, "topic", true);
            this.inicializado = true;
        } catch (Exception e) {
            // Si falla, lanzamos IOException para que el servicio lo capte y lo maneje
            throw new IOException("No se pudo conectar a RabbitMQ", e);
        }
    }

    @Override
    public void publicarEvento(Evento evento) throws IOException {
        init(); // Intentará conectar si no lo estaba
        String mensaje = gson.toJson(evento);
        String routingKey = "bus.usuarios." + evento.getTipo();
        channel.basicPublish(exchangeName, routingKey,
                new AMQP.BasicProperties.Builder().contentType("application/json").build(),
                mensaje.getBytes());
    }

    @Override
    public void close() throws IOException, TimeoutException {
        if (channel != null && channel.isOpen()) channel.close();
        if (connection != null && connection.isOpen()) connection.close();
    }
}
