package productos.categoriasDataLoader;


import java.io.InputStream;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import productos.servicios.ServicioCategorias;

@Component
public class CategoriaDataLoader implements ApplicationRunner{

	private final ServicioCategorias servicioCategorias;

    public CategoriaDataLoader(ServicioCategorias servicioCategorias) {
        this.servicioCategorias = servicioCategorias;
    }
    
	@Override
	public void run(ApplicationArguments args) throws Exception {
		if (servicioCategorias.contarCategorias() == 0) {
            String[] xmlFiles = {
                "/xml/Arte_y_ocio.xml",
                "/xml/Bebes_y_peques.xml",
                "/xml/Bricolaje.xml",
                "/xml/Camaras_y_opticas.xml",
                "/xml/Casa_y_jardin.xml",
                "/xml/Economia_e_industria.xml",
                "/xml/Electronica.xml",
                "/xml/Elementos_religiosos_y_ceremoniales.xml",
                "/xml/Equipamiento_deportivo.xml",
                "/xml/Juegos_y_juguetes.xml",
                "/xml/Maletas_y_bolsos_de_viaje.xml",
                "/xml/Material_de_oficina.xml",
                "/xml/Mobiliario.xml",
                "/xml/Multimedia.xml",
                "/xml/Productos_para_mascotas_y_animales.xml",
                "/xml/Ropa_y_accesorios.xml",
                "/xml/Salud_y_belleza.xml",
                "/xml/Software.xml",
                "/xml/Vehiculos_y_recambios.xml"
            };

            for (String xmlPath : xmlFiles) {
                try (InputStream is = getClass().getResourceAsStream(xmlPath)) {
                    if (is == null) {
                        System.err.println("No se encuentra: " + xmlPath);
                        continue;
                    }
                    servicioCategorias.cargarJerarquiaCategorias(is);
                }
            }
        }
		
	}

}
