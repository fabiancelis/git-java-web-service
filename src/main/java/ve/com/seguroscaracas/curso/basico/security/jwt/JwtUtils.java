package ve.com.seguroscaracas.curso.basico.security.jwt;

import java.util.Date;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;

@Component
public class JwtUtils {

	private static final Logger logger = LoggerFactory.getLogger(JwtUtils.class);
	@Value("${reserva.app.jwtSecret}")
	private String jwtSecret;
	@Value("${reserva.app.jwtExpirationMs}")
	private int jwtExpirationMs;
	@Value("${reserva.app.password.jwtExpirationMs}")
	private int jwtPasswordExpirationMs;
	
	public String generateJwtToken(String username) {
		
		Algorithm algorithm = Algorithm.HMAC256(jwtSecret);
		
		return JWT.create()
				  .withIssuer("padelmonumentalAPI")
				  .withSubject(username)
				  .withIssuedAt(new Date())
				  .withExpiresAt(new Date(System.currentTimeMillis() + jwtExpirationMs))
				  .withJWTId(UUID.randomUUID()
				    .toString())
				  .withNotBefore(new Date(System.currentTimeMillis() + 1000L))
				  .sign(algorithm);
				
	}
	public String getUserNameFromJwtToken(String authToken) {
		Algorithm algorithm = Algorithm.HMAC256(jwtSecret);
		
		JWTVerifier verifier = JWT.require(algorithm)
				  .withIssuer("padelmonumentalAPI")
				  .acceptLeeway(jwtExpirationMs)
				  .build();
		
		try {
			DecodedJWT decodedJWT = verifier.verify(authToken);
			return decodedJWT.getSubject();
		} catch (JWTVerificationException e) {
			logger.error("getUserNameFromJwtToken Invalid JWT token: {}", e.getMessage());
		}
		return "";
	}
	public boolean validateJwtToken(String authToken) {
		
		Algorithm algorithm = Algorithm.HMAC256(jwtSecret);
		
		JWTVerifier verifier = JWT.require(algorithm)
				  .withIssuer("padelmonumentalAPI")
				  .acceptNotBefore(jwtExpirationMs)
				  .build();
		
		try {
			verifier.verify(authToken);
			return true;
		} catch (JWTVerificationException e) {
			logger.error(authToken);
			logger.error("validateJwtToken Invalid JWT token: {}", e.getMessage());
		}
		return false;
	}
	
	public String generateJwtPasswordToken(String email) {
		
		Algorithm algorithm = Algorithm.HMAC256(jwtSecret);
		
		return JWT.create()
				  .withIssuer("padelmonumentalAPI")
				  .withSubject(email)
				  .withIssuedAt(new Date())
				  .withExpiresAt(new Date(System.currentTimeMillis() + jwtPasswordExpirationMs))
				  .withJWTId(UUID.randomUUID()
				    .toString())
				  .withNotBefore(new Date(System.currentTimeMillis() + 1000L))
				  .sign(algorithm);
				
	}
	
public String generateJwtReservacionToken(String email, int id) {
		
		Algorithm algorithm = Algorithm.HMAC256(jwtSecret);
		
		return JWT.create()
				  .withIssuer("padelmonumentalAPI")
				  .withSubject(email)
				  .withClaim("id", id)
				  .withIssuedAt(new Date())
				  .withExpiresAt(new Date(System.currentTimeMillis() + jwtPasswordExpirationMs))
				  .withJWTId(UUID.randomUUID()
				    .toString())
				  .withNotBefore(new Date(System.currentTimeMillis() + 1000L))
				  .sign(algorithm);
				
	}
}
