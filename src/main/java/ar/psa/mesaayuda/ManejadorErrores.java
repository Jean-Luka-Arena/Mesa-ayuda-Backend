package ar.psa.mesaayuda;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingRequestHeaderException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class ManejadorErrores {

    @ExceptionHandler({
        MethodArgumentNotValidException.class,
        MissingRequestHeaderException.class,
        HttpMessageNotReadableException.class,
        MethodArgumentTypeMismatchException.class
    })
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> pedidoInvalido() {
        return Map.of("error", "Faltan datos obligatorios o hay valores inválidos");
    }

    @ExceptionHandler(IncidenteNoEncontrado.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> noEncontrado(IncidenteNoEncontrado error) {
        return Map.of("error", error.getMessage());
    }

    @ExceptionHandler(OperacionNoPermitida.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> noPermitida(OperacionNoPermitida error) {
        return Map.of("error", error.getMessage());
    }
}
