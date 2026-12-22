package productos.servicios;

import java.io.InputStream;
import java.util.List;
import javax.transaction.Transactional;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import productos.dominio.Categoria;
import productos.repositorio.RepositorioCategoriaJPA;
import repositorio.EntidadNoEncontrada;
import repositorio.RepositorioException;

@Service
@Transactional
public class ServicioCategorias implements IServicioCategoria{
	
	private RepositorioCategoriaJPA repositorioC;
	
	@Autowired
    private RepositorioCategoriaJPA categoriaRepository;
	
	@Autowired
	public ServicioCategorias(RepositorioCategoriaJPA repositorioC) {
		this.repositorioC = repositorioC;
	}

	public long contarCategorias() {
		return categoriaRepository.count();
	}
	
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * Carga un fichero XML y lo registra en la base de SQL con JPA
	 * @param ruta
	 * @throws RepositorioException
	 * @throws EntidadNoEncontrada
	 * @throws JAXBException
	 */
	public void cargarJerarquiaCategorias(InputStream ruta) throws JAXBException, RepositorioException, EntidadNoEncontrada {
        JAXBContext contexto = JAXBContext.newInstance(Categoria.class);
        Unmarshaller unmarshaller = contexto.createUnmarshaller();

        Categoria categoriaPrincipal = (Categoria) unmarshaller.unmarshal(ruta);
        
        registrarCategoria(categoriaPrincipal.getNombre(), categoriaPrincipal.getDescripcion(), categoriaPrincipal.getRuta(), categoriaPrincipal.getId(), categoriaPrincipal.getSubcategorias());
	}
	/**
	 * Metodo que modifica la descripcion de una categoria pasandole como parametros su id y la nueva descripcion
	 * @param idCategoria
	 * @param nuevaDescripcion
	 * @throws RepositorioException
	 * @throws EntidadNoEncontrada
	 */
	public void modificarDescripcionCategoria(String idCategoria, String nuevaDescripcion) throws RepositorioException, EntidadNoEncontrada {
	    
		Categoria c =repositorioC.findById(idCategoria).orElseThrow(() -> new EntidadNoEncontrada("Categoria no encontrada"));
		c.setDescripcion(nuevaDescripcion);
		repositorioC.save(c);
	}
	
	public List<Categoria> recuperarDescendientesDeUnaCategoria(String id) throws RepositorioException, EntidadNoEncontrada{
		return repositorioC.recuperarDescendientesDeUnaCategoria(id);
	}
	
	@Override
	public List<Categoria> recuperarCategoriasRaiz() {
		return repositorioC.recuperarCategoriasRaiz();
	}
	//////////////////////////////////////////////////////////////////
	//////////////////////JPA/////////////////////////////////////////
	//////////////////////////////////////////////////////////////////

	@Override
	public String registrarCategoria(String nombre, String descripcion, String ruta, String id, List<Categoria> subcategorias){
		if(nombre == null || nombre.isEmpty()) {
			throw new IllegalArgumentException("nombre: no debe ser nulo ni vacio");
		}
		if(ruta == null || ruta.isEmpty()) {
			throw new IllegalArgumentException("ruta: no debe ser nulo ni vacio");
		}
	    
		Categoria categoria = new Categoria(nombre, descripcion, ruta, id, subcategorias);
		
		repositorioC.save(categoria);
		return categoria.getId();
	}
	
	/**
	 * Elimina una categoria de la base de datos a traves del id que le pasas como parametro
	 * @param id
	 * @throws RepositorioException
	 * @throws EntidadNoEncontrada
	 */
	@Override
	public void eliminarCategoria(String id) throws RepositorioException, EntidadNoEncontrada {
		if(id==null || id.isEmpty()) {
			throw new IllegalArgumentException("id: no debe ser nulo ni vacio");
		}
		repositorioC.delete(repositorioC.findById(id).orElseThrow(() -> new EntidadNoEncontrada("Categoria no encontrada")));
		
	}
	/**
	 * Modifica una categoria entera de la base de datos
	 * @param c
	 * @throws RepositorioException
	 * @throws EntidadNoEncontrada
	 */
	@Override
	public void modificarCategoria(Categoria c) throws RepositorioException, EntidadNoEncontrada {
		if(c == null) {
			throw new IllegalArgumentException("Categoria: no debe ser nulo");
		}
		repositorioC.save(c);
	}
	
	/**
	 * Recupera una categoria a través del id
	 * @param id
	 * @throws RepositorioException
	 * @throws EntidadNoEncontrada
	 */
	@Override
	public Categoria recuperarCategoria(String id) throws RepositorioException, EntidadNoEncontrada {
		if(id == null || id.isEmpty()) {
			throw new IllegalArgumentException("id: no debe ser nulo ni vacio");
		}
		return repositorioC.findById(id).orElseThrow(() -> new EntidadNoEncontrada("Categoria no encontrada"));
	}
	
	/**
	 * Recupera todas las categorias de la base de datos
	 * @throws RepositorioException
	 */
	@Override
	public List<Categoria> recuperarTodasCategorias() throws RepositorioException {
		return repositorioC.findAll();
		
	}

	
	
}
