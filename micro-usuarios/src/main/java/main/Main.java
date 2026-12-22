package main;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;
import org.glassfish.jersey.servlet.ServletContainer;

import usuarios.adaptadores.Consumidor;
import usuarios.adaptadores.Productor;
import usuarios.puertos.PublicadorEventos;
import usuarios.servicios.IServicioUsuario;
import usuarios.servicios.ServicioUsuario;
public class Main {

	public static void main(String[] args) throws Exception {
        Server server = new Server(8080);
        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        context.setContextPath("/");
        server.setHandler(context);
        
        PublicadorEventos publicador = new Productor();
        IServicioUsuario servicioUsuario = new ServicioUsuario(publicador);
        
        Consumidor consumidor = new Consumidor(servicioUsuario);
        consumidor.startConsuming();
        
        ServletHolder jerseyServlet = new ServletHolder(new ServletContainer());
        // Aquí pones el paquete donde están tus controladores JAX-RS (ej: "usuarios.rest")
        jerseyServlet.setInitParameter("jersey.config.server.provider.packages", "usuarios.rest");
        context.addServlet(jerseyServlet, "/*");
        
        server.start();
        server.join();
        
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                publicador.close();
                consumidor.close();
            } catch (IOException e) {
                e.printStackTrace();
            } catch (TimeoutException e) {
				e.printStackTrace();
			}
        }));
	}

}
