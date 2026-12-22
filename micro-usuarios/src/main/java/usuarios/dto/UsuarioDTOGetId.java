package usuarios.dto;

import dominio.Usuario;

public class UsuarioDTOGetId {
	
	private String id;
    private String email;
    private String nombre;
    private String apellidos;
    private String telefono;
    private boolean administrador;
    private int contadorCompras;
    private int contadorVentas;
    private String gitHubLogin;
    private String fechaNacimiento; // String en lugar de LocalDate

    public UsuarioDTOGetId(Usuario usuario) {
        this.id = usuario.getId();
        this.email = usuario.getEmail();
        this.nombre = usuario.getNombre();
        this.apellidos = usuario.getApellidos();
        this.telefono = usuario.getTelefono();
        this.administrador = usuario.getAdministrador();
        this.contadorCompras = usuario.getContadorCompras();
        this.contadorVentas = usuario.getContadorVentas();
        this.gitHubLogin = usuario.getGitHubLogin();
        this.fechaNacimiento = usuario.getFechaNacimiento() != null ? usuario.getFechaNacimiento().toString() : null;
    }

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public boolean isAdministrador() {
		return administrador;
	}

	public void setAdministrador(boolean administrador) {
		this.administrador = administrador;
	}

	public int getContadorCompras() {
		return contadorCompras;
	}

	public void setContadorCompras(int contadorCompras) {
		this.contadorCompras = contadorCompras;
	}

	public int getContadorVentas() {
		return contadorVentas;
	}

	public void setContadorVentas(int contadorVentas) {
		this.contadorVentas = contadorVentas;
	}

	public String getGitHubLogin() {
		return gitHubLogin;
	}

	public void setGitHubLogin(String gitHubLogin) {
		this.gitHubLogin = gitHubLogin;
	}

	public String getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
    
    
}
