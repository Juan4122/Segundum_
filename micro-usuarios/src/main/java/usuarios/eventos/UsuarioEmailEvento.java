package usuarios.eventos;

public class UsuarioEmailEvento extends Evento{

	private String email;
	public UsuarioEmailEvento(String email) {
		super("", "usuario-email");
		this.email = email;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	

}
