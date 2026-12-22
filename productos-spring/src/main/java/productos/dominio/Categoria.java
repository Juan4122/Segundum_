package productos.dominio;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.Collections;
import java.util.LinkedList;

@Entity
@XmlRootElement(name = "categoria")
public class Categoria {

	@Id
	private String id;
	private String nombre;
	@Lob
	private String descripcion;
	@Lob
	private String ruta;
	
	@ManyToOne 
    @XmlTransient
    @JsonBackReference
    private Categoria parent;

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, orphanRemoval = true)
    @XmlElement(name = "categoria")
    @JsonManagedReference
	private List<Categoria> subcategorias = new LinkedList<Categoria>();

	/**
	 * Clase que gestiona la creacion de Categorias
	 * Constructor vacio para la base de datos
	 */
	public Categoria() {
		
	}

	/**
	 * Constructor con id
	 * @param nombre
	 * @param descripcion
	 * @param ruta
	 * @param id
	 */
	public Categoria(String nombre, String descripcion, String ruta, String id, List<Categoria> subcategorias) {
		this.id = id;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.ruta = ruta;
		for(Categoria c : subcategorias) {
			this.addSubcategoriaRecursiva(c);
		}
	}

	// Getters
	@XmlAttribute(name = "id")
	public String getId() {
		return this.id;
	}
	
	@XmlElement(name = "nombre")
	public String getNombre() {
		return nombre;
	}

	@XmlTransient
	public String getDescripcion() {
		if(descripcion == null) {
			return "";
		}
		return descripcion;
	}

	@XmlAttribute(name = "ruta")
	public String getRuta() {
		return ruta;
	}

	public List<Categoria> getSubcategorias() {
		return Collections.unmodifiableList(subcategorias);
	}
	
	private void addSubcategoriaRecursiva(Categoria sub) {
	    this.addSubcategoria(sub);

	    List<Categoria> copiaHijos = new LinkedList<>(sub.subcategorias);

	    for (Categoria child : copiaHijos) {
	        sub.addSubcategoriaRecursiva(child);
	    }
	}
	
	private void addSubcategoria(Categoria sub) {
        sub.setParent(this);
        this.subcategorias.add(sub);
    }
	
	public void setParent(Categoria c) {
		this.parent = c;
	}
	public Categoria getParent() {
        return parent;
    }

	// Setters
	/**
	 * @param nombre
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * @param ruta
	 */
	public void setRuta(String ruta) {
		this.ruta = ruta;
	}
	/**
	 * @param descripcion
	 */
	public void setDescripcion(String descripcion) {
		this.descripcion=descripcion;
	}
	/**
	 * @param id
	 */
	public void setId(String id) {
		this.id = id;

	}
	
	
}
