package ar.psa.finanzas.domain.exception;

public class PerfilDuplicadoException extends RuntimeException {

    public PerfilDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
