package usuarios.adaptadores;

import com.rabbitmq.client.*;

import usuarios.servicios.IServicioUsuario;
import usuarios.servicios.ServicioUsuario;

import com.google.gson.Gson;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.TimeoutException;

public class Consumidor {
	private final String exchangeName = "bus";
    private final String queueName = "usuarios";
    private final String routingKey = "bus.compraventas.compraventa-creada";
    private Connection connection;
    private Channel channel;
    private final IServicioUsuario servicioUsuario; // inyecta o pasa por constructor
    private final Gson gson = new Gson();

    public Consumidor(IServicioUsuario servicioUsuario) throws IOException, TimeoutException, KeyManagementException, NoSuchAlgorithmException, URISyntaxException {
        this.servicioUsuario = servicioUsuario;
        String uri = System.getenv("RABBITMQ_URI");
        if (uri == null || uri.isEmpty()) throw new IllegalStateException("Falta RABBITMQ_URI");
        ConnectionFactory factory = new ConnectionFactory();
        factory.setUri(uri);
        factory.setAutomaticRecoveryEnabled(true);
        this.connection = factory.newConnection();
        this.channel = connection.createChannel();

        // Declarar exchange (si no existe, se crea; si ya existe, no afecta)
        channel.exchangeDeclare(exchangeName, "topic", true);
        // Declarar cola propia
        channel.queueDeclare(queueName, true, false, false, null);
        // Enlazar
        channel.queueBind(queueName, exchangeName, routingKey);
    }

    public void startConsuming() throws IOException {
        // Consumir mensajes
        DeliverCallback deliverCallback = (consumerTag, message) -> {
            String body = new String(message.getBody(), StandardCharsets.UTF_8);
            System.out.println(" [x] Recibido: " + body);
            // Procesar evento
            procesarEvento(body);
        };
        channel.basicConsume(queueName, true, deliverCallback, consumerTag -> {});
    }

    private void procesarEvento(String json) {
        // Parsear con Gson
        var jsonObject = gson.fromJson(json, java.util.Map.class);
        String tipo = (String) jsonObject.get("tipo");
        if ("compraventa-creada".equals(tipo)) {
            String idComprador = (String) jsonObject.get("idComprador");
            String idVendedor = (String) jsonObject.get("idVendedor");
            // Llamar al servicio para incrementar contadores
            servicioUsuario.incrementarContadorCompras(idComprador);
            servicioUsuario.incrementarContadorVentas(idVendedor);
        }
    }

    public void close() throws IOException, TimeoutException {
        if (channel != null && channel.isOpen()) channel.close();
        if (connection != null && connection.isOpen()) connection.close();
    }
}
