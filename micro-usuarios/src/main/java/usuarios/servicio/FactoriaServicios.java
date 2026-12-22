package usuarios.servicio;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

import usuarios.adaptadores.Productor;
import usuarios.puertos.PublicadorEventos;
import usuarios.servicios.ServicioUsuario;
import usuarios.utils.PropertiesReader;

/*
 * Factoría que encapsula la implementación de un servicio.
 * 
 * Utiliza un fichero de propiedades para cargar la implementación.
 *
 * Los servicios se gestionan como un singleton (instancia única).
 *
 */

public class FactoriaServicios {
	
	private static final String PROPERTIES = "servicios.properties";
    private static Map<Class<?>, Object> servicios = new HashMap<>();
    
    // Instancia única del publicador (se crea bajo demanda y con lazy)
    private static PublicadorEventos publicador;
    
    private static synchronized PublicadorEventos getPublicador() {
        if (publicador == null) {
            publicador = new Productor(); // tu productor con lazy connection
        }
        return publicador;
    }
    
    @SuppressWarnings("unchecked")
    public static <T> T getServicio(Class<T> servicio) {
        try {
            if (servicios.containsKey(servicio)) {
                return (T) servicios.get(servicio);
            }
            PropertiesReader properties = new PropertiesReader(PROPERTIES);
            String clase = properties.getProperty(servicio.getName());
            Class<?> clazz = Class.forName(clase);
            
            T servicioInstancia;
            if (clazz == ServicioUsuario.class) {
                Constructor<?> constructor = clazz.getConstructor(PublicadorEventos.class);
                servicioInstancia = (T) constructor.newInstance(getPublicador());
            } else {
                // Para otros servicios, constructor sin parámetros
                servicioInstancia = (T) clazz.getConstructor().newInstance();
            }
            
            servicios.put(servicio, servicioInstancia);
            return servicioInstancia;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("No se ha podido obtener la implementación del servicio: " + servicio.getName());
        }
    }
	
}
