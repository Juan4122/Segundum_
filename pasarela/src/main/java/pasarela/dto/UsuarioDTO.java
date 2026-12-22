package pasarela.dto;

public class UsuarioDTO {
    private String id;
    private String nombre;
    private boolean administrador;

    // Constructor vacío necesario para Jackson
    public UsuarioDTO() {}
    
    

    public UsuarioDTO(String id, String nombre, boolean administrador) {
		this.id = id;
		this.nombre = nombre;
		this.administrador = administrador;
	}



	// Getters (necesarios para la serialización/deserialización)
    public String getId() { 
    	return id; 
    }
    
    public String getNombre() { 
    	return nombre; 
    }
    
    public boolean isAdministrador() { 
    	return administrador; 
    }
    
    public String getRol() {
        return administrador ? "ADMIN" : "USUARIO";
    }

    // Setters (si Jackson los necesita)
    public void setId(String id) { 
    	this.id = id;
    }
    
    public void setNombre(String nombre) { 
    	this.nombre = nombre; 
    }
    
    public void setAdministrador(boolean administrador) { 
    	this.administrador = administrador; 
    }

}
