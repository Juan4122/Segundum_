package compraventa.rest.excepciones;

public class TratamientoIllegalArgumentException {
    public RespuestaError handleIllegalArgumentException(IllegalArgumentException e) {
        return new RespuestaError("Bad Request", e.getMessage());
    }

    public static class RespuestaError {
        private String estado;
        private String mensaje;

        public RespuestaError(String estado, String mensaje) {
            this.estado = estado;
            this.mensaje = mensaje;
        }

        public String getEstado() {
            return estado;
        }

        public void setEstado(String estado) {
            this.estado = estado;
        }

        public String getMensaje() {
            return mensaje;
        }

        public void setMensaje(String mensaje) {
            this.mensaje = mensaje;
        }

    }
}
