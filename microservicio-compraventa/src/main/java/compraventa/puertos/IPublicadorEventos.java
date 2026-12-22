package compraventa.puertos;

import compraventa.eventos.Evento;

public interface IPublicadorEventos {

	void publicarEvento(Evento evento);
}
