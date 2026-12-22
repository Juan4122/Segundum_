package usuarios.servicios;

public class UsuarioResumen {
	
	String nombre;
	String apellidos;
	String email;
	String telefono;
	
	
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

	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	@Override
	public String toString() {
		return "UsuarioResumen [nombre=" + nombre + ", apellidos=" + apellidos + ", email=" + email + ", telefono=" + telefono + "]";
	}
	
	
}
