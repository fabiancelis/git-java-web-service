package ve.com.seguroscaracas.curso.basico;

import java.io.PrintWriter;
import java.io.StringWriter;

import javax.ws.rs.ForbiddenException;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import ve.com.seguroscaracas.curso.basico.commons.exception.DgFarmException;
import ve.com.seguroscaracas.curso.basico.commons.exception.HandledException;
import ve.com.seguroscaracas.curso.basico.commons.exception.NotHandledException;
import ve.com.seguroscaracas.curso.basico.message.ErrorResponse;
import ve.com.seguroscaracas.curso.basico.service.exception.TokenRefreshException;

@ControllerAdvice
public class RestResponseEntityExceptionHandler extends ResponseEntityExceptionHandler {
	
	@ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED) // exception handled
    public ResponseEntity<ErrorResponse> handleAccessDeniedException(
        Exception e
    ) {
        HttpStatus status = HttpStatus.UNAUTHORIZED; // 401

        return new ResponseEntity<>(
            new ErrorResponse(
              status, 
              e.getMessage()
            ),
            status
        );
    }
	
	@ExceptionHandler(HttpClientErrorException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED) // exception handled
    public ResponseEntity<ErrorResponse> handleUnauthorizedExceptions(
        Exception e
    ) {
        HttpStatus status = HttpStatus.UNAUTHORIZED; // 401

        return new ResponseEntity<>(
            new ErrorResponse(
              status, 
              e.getMessage()
            ),
            status
        );
    }
	
	
	@ExceptionHandler(ForbiddenException.class) // exception handled
    public ResponseEntity<ErrorResponse> handleForbidenExceptions(
        Exception e
    ) {
        // ... potential custom logic
		HttpStatus status = HttpStatus.FORBIDDEN; // 403

        return new ResponseEntity<>(
            new ErrorResponse(
              status, 
              e.getMessage()
            ),
            status
        );
    }
	
	@ExceptionHandler(TokenRefreshException.class) // exception handled
    public ResponseEntity<ErrorResponse> handleTokenRefreshExceptionExceptions(
        Exception e
    ) {
        // ... potential custom logic

        HttpStatus status = HttpStatus.FORBIDDEN; // 403

        return new ResponseEntity<>(
            new ErrorResponse(
              status, 
              e.getMessage()
            ),
            status
        );
    }
	
	@ExceptionHandler(HandledException.class) // exception handled
    public ResponseEntity<ErrorResponse> handleExceptionsDgFarmHandledExceptions(
		DgFarmException e
    ) {
        // ... potential custom logic

        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR; // 200

        return new ResponseEntity<>(
            new ErrorResponse(
              status, 
              1,
              e.getMessage(), 
              e.getTransaccion()
            ),
            status
        );
    }
	
	@ExceptionHandler(NotHandledException.class) // exception handled
    public ResponseEntity<ErrorResponse> handleExceptionsDgFarmNotHandledExceptions(
		DgFarmException e
    ) {
        // ... potential custom logic

        HttpStatus status = HttpStatus.OK;// 500

        return new ResponseEntity<>(
            new ErrorResponse(
              status, 
              -1,
              e.getMessage(), 
              e.getTransaccion()
            ),
            status
        );
    }

    // fallback method
    @ExceptionHandler(Exception.class) // exception handled
    public ResponseEntity<ErrorResponse> handleExceptions(
        Exception e
    ) {
        // ... potential custom logic

        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR; // 500

    // converting the stack trace to String
    StringWriter stringWriter = new StringWriter();
    PrintWriter printWriter = new PrintWriter(stringWriter);
    e.printStackTrace(printWriter);
    String stackTrace = stringWriter.toString();

        return new ResponseEntity<>(
            new ErrorResponse(
              status, 
              e.getMessage(), 
              stackTrace // specifying the stack trace in case of 500s
            ),
            status
        );
    }
    
}
