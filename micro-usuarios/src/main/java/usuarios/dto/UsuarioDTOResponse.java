package usuarios.dto;

import dominio.Usuario;

public class UsuarioDTOResponse {
    private String id;
    private String nombre;
    private boolean administrador;

    // Constructor que recibe la entidad Usuario
    public UsuarioDTOResponse(Usuario usuario) {
        this.id = usuario.getId();
        if(usuario.getNombre() == null) {
        	this.nombre = null;
        }else {
        	this.nombre = (usuario.getNombre()+" "+usuario.getApellidos());
        }
        this.administrador = usuario.getAdministrador();
    }

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public boolean isAdministrador() {
		return administrador;
	}

	public void setAdministrador(boolean administrador) {
		this.administrador = administrador;
	}
}
