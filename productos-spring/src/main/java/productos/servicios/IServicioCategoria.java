package productos.servicios;


import java.io.InputStream;
import java.util.List;

import javax.xml.bind.JAXBException;

import productos.dominio.Categoria;
import repositorio.EntidadNoEncontrada;
import repositorio.RepositorioException;

public interface IServicioCategoria {
	
	public long contarCategorias();
	
	public String registrarCategoria(String nombre, String descripcion, String ruta, String id,List<Categoria> subcategorias) throws RepositorioException, EntidadNoEncontrada;
	public void eliminarCategoria(String id) throws RepositorioException, EntidadNoEncontrada;
	public void modificarCategoria(Categoria c) throws RepositorioException, EntidadNoEncontrada;
	public Categoria recuperarCategoria(String id) throws RepositorioException, EntidadNoEncontrada;
	public List<Categoria> recuperarTodasCategorias() throws RepositorioException;
	
	public void cargarJerarquiaCategorias(InputStream ruta) throws JAXBException, RepositorioException, EntidadNoEncontrada;
	public void modificarDescripcionCategoria(String idCategoria, String nuevaDescripcion) throws RepositorioException, EntidadNoEncontrada;
	public List<Categoria> recuperarDescendientesDeUnaCategoria(String id) throws RepositorioException, EntidadNoEncontrada;
	public List<Categoria> recuperarCategoriasRaiz();
	
}
