package usuarios.puertos;

import java.io.IOException;
import java.util.concurrent.TimeoutException;

import usuarios.eventos.Evento;

public interface PublicadorEventos {
	public void publicarEvento(Evento evento) throws IOException;

	void close() throws IOException, TimeoutException;
}
