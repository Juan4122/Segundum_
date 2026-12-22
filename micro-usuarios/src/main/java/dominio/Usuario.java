package dominio;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

import usuarios.repositorio.Identificable;


@XmlRootElement
@Entity
@Table(name = "usuarios")
public class Usuario implements Identificable{
	@Id
	@GeneratedValue(strategy=GenerationType.TABLE)
	private String id;
	private String gitHubLogin;
	private String email;
	private String nombre;
	private String apellidos;
	private String clave;
	private LocalDate fechaNacimiento;
	private String telefono;
	private boolean administrador;
	private int contadorCompras;
	private int contadorVentas;
	/**
	 * Clase que se encarga de recoger los datos para la creacion de un usuario
	 * Constructor sin parametros para la base de datos
	 */
	public Usuario() {
		
	}
	
	public Usuario(String email, String nombre, String apellidos, String clave, LocalDate fechaNacimiento,
			String telefono, int contadorCompras, int contadorVentas, String gitHubLogin) {

		this.id = null;
		this.email = email;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.clave = clave;
		this.fechaNacimiento = fechaNacimiento;
		this.telefono = telefono;
		this.administrador = false;
		this.contadorCompras = contadorCompras;
		this.contadorVentas = contadorVentas;
		this.gitHubLogin = gitHubLogin;
	}
	
	
	//GETTERS
	public String getEmail() {
		return email;
	}

	public String getNombre() {
		return nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public String getClave() {
		return clave;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public String getTelefono() {
		return telefono;
	}

	public Boolean getAdministrador() {
		return administrador;
	}

	
	//SETTERS
	/**
	 * @param email
	 */
	public void setEmail(String email) {
		this.email = email;
	}
	/**
	 * @param nombre
	 */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	/**
	 * @param apellidos
	 */
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	/**
	 * @param clave
	 */
	public void setClave(String clave) {
		this.clave = clave;
	}
	/**
	 * @param fechaNacimineto
	 */
	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	/**
	 * @param telefono
	 */
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	/**
	 * @param administrador
	 */
	public void setAdministrador(Boolean administrador) {
		this.administrador = administrador;
	}


	
	
	public String getGitHubLogin() {
		return gitHubLogin;
	}

	public void setGitHubLogin(String gitHubLogin) {
		this.gitHubLogin = gitHubLogin;
	}

	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return this.id;
	}

	/**
	 * @param id
	 */
	@Override
	public void setId(String id) {
		this.id=id;
	}
	
	public int getContadorCompras() {
		return contadorCompras;
	}
	public void setContadorCompras(int contadorCompras) {
		this.contadorCompras = contadorCompras;
	}
	public void increaseContadorCompras() {
		this.contadorCompras++;
	}
	
	public int getContadorVentas() {
		return contadorVentas;
	}
	public void setContadorVentas(int contadorVentas) {
		this.contadorVentas = contadorVentas;
	}
	public void increaseContadorVentas() {
		this.contadorVentas++;
	}
	
	
}
