package ve.com.seguroscaracas.curso.basico.service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.FORBIDDEN)
public class TokenRefreshException extends RuntimeException {

	/**
	 * Serial generado aleatoriamente.
	 */
	private static final long serialVersionUID = 7286020340781978602L;

	public TokenRefreshException(String token, String message) {
	    super(String.format("Failed for [%s]: %s", token, message));
	}			
}
