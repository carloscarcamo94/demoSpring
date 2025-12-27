package sv.edu.ufg.demo.configs;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import sv.edu.ufg.demo.exceptions.ProductoNotFoundException;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Anotación que indica que esta clase maneja excepciones globalmente para los controladores REST.
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Maneja excepciones de validación de argumentos del método.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, List<String>>> handleValidationErrors(MethodArgumentNotValidException ex) {
        // Obtiene la lista de mensajes de error de los campos que fallaron en la validación.
        List<String> errors = ex.getBindingResult().getFieldErrors()
                .stream().map(FieldError::getDefaultMessage).collect(Collectors.toList());
        // Retorna una respuesta con la lista de errores y el estado HTTP 400 (Bad Request).
        return new ResponseEntity<>(getErrorsMap(errors), new HttpHeaders(), HttpStatus.BAD_REQUEST);
    }

    // Convierte la lista de errores en un mapa de errores.
    private Map<String, List<String>> getErrorsMap(List<String> errors) {
        Map<String, List<String>> errorResponse = new HashMap<>();
        errorResponse.put("errors", errors);
        return errorResponse;
    }

    // Maneja excepciones personalizadas cuando no se encuentra un producto.
    @ExceptionHandler(ProductoNotFoundException.class)
    public ResponseEntity<Map<String, List<String>>> handleNotFoundException(ProductoNotFoundException ex) {
        // Obtiene el mensaje de la excepción y lo pone en una lista.
        List<String> errors = Collections.singletonList(ex.getMessage());
        // Retorna una respuesta con el mensaje de error y el estado HTTP 404 (Not Found).
        return new ResponseEntity<>(getErrorsMap(errors), new HttpHeaders(), HttpStatus.NOT_FOUND);
    }

    // Maneja excepciones generales no controladas.
    @ExceptionHandler(Exception.class)
    public final ResponseEntity<Map<String, List<String>>> handleGeneralExceptions(Exception ex) {
        // Obtiene el mensaje de la excepción y lo pone en una lista.
        List<String> errors = Collections.singletonList(ex.getMessage());
        // Retorna una respuesta con el mensaje de error y el estado HTTP 500 (Internal Server Error).
        return new ResponseEntity<>(getErrorsMap(errors), new HttpHeaders(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Maneja excepciones de tiempo de ejecución no controladas.
    @ExceptionHandler(RuntimeException.class)
    public final ResponseEntity<Map<String, List<String>>> handleRuntimeExceptions(RuntimeException ex) {
        // Obtiene el mensaje de la excepción y lo pone en una lista.
        List<String> errors = Collections.singletonList(ex.getMessage());
        // Retorna una respuesta con el mensaje de error y el estado HTTP 500 (Internal Server Error).
        return new ResponseEntity<>(getErrorsMap(errors), new HttpHeaders(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
