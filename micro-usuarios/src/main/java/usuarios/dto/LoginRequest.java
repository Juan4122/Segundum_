package usuarios.dto;

public class LoginRequest {
	private String email;
	private String clave;
	public LoginRequest(String email, String clave) {
		this.email = email;
		this.clave = clave;
	}
	public String getUsername() {
		return email;
	}
	public void setUsername(String email) {
		this.email = email;
	}
	public String getClave() {
		return clave;
	}
	public void setClave(String clave) {
		this.clave = clave;
	}
	
	
}
