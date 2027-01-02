package ar.psa.finanzas.domain.exception;

public class ProyectoSinConfigurarException extends RuntimeException {

    public ProyectoSinConfigurarException(String mensaje) {
        super(mensaje);
    }
}
