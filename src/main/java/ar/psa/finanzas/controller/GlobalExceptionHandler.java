package ar.psa.finanzas.controller;

import ar.psa.finanzas.domain.exception.EntidadNoEncontradaException;
import ar.psa.finanzas.domain.exception.ImplementacionesNoDisponibleException;
import ar.psa.finanzas.domain.exception.PerfilDuplicadoException;
import ar.psa.finanzas.domain.exception.ProyectoSinConfigurarException;
import ar.psa.finanzas.domain.exception.ValidacionException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(ValidacionException.class)
    public ResponseEntity<ErrorResponse> validacion(ValidacionException e) {
        return error(HttpStatus.BAD_REQUEST, "DATOS_INVALIDOS", e.getMessage());
    }

    @ExceptionHandler(EntidadNoEncontradaException.class)
    public ResponseEntity<ErrorResponse> noEncontrada(EntidadNoEncontradaException e) {
        return error(HttpStatus.NOT_FOUND, "NO_ENCONTRADO", e.getMessage());
    }

    @ExceptionHandler(PerfilDuplicadoException.class)
    public ResponseEntity<ErrorResponse> duplicado(PerfilDuplicadoException e) {
        return error(HttpStatus.CONFLICT, "PERFIL_DUPLICADO", e.getMessage());
    }

    @ExceptionHandler(ImplementacionesNoDisponibleException.class)
    public ResponseEntity<ErrorResponse> sinImplementaciones(ImplementacionesNoDisponibleException e) {
        return error(HttpStatus.SERVICE_UNAVAILABLE, "IMPLEMENTACIONES_NO_DISPONIBLE", e.getMessage());
    }

    @ExceptionHandler(ProyectoSinConfigurarException.class)
    public ResponseEntity<ErrorResponse> sinConfigurar(ProyectoSinConfigurarException e) {
        return error(HttpStatus.CONFLICT, "PROYECTO_SIN_CONFIGURAR", e.getMessage());
    }

    private static ResponseEntity<ErrorResponse> error(HttpStatus estado, String codigo, String mensaje) {
        return ResponseEntity.status(estado).body(new ErrorResponse(codigo, mensaje));
    }
}
