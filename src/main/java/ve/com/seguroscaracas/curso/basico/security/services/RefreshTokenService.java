package ve.com.seguroscaracas.curso.basico.security.services;

import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import ve.com.seguroscaracas.curso.basico.commons.domain.RefreshToken;
import ve.com.seguroscaracas.curso.basico.commons.domain.Usuario;
import ve.com.seguroscaracas.curso.basico.service.exception.TokenRefreshException;

@Service
public class RefreshTokenService {

//	private static final Logger logger = LoggerFactory.getLogger(RefreshTokenService.class);
	
//	@Autowired
//	ConsultaDao consultaDao;
//	
//	@Autowired
//	private AgregaDao agregaDao;

	@Value("${reserva.app.jwtRefreshExpirationMs}")
	private int jwtRefreshExpirationMs;

//	public Optional<RefreshToken> findByToken(String token) {
//		RequestGeneric request = new RequestGeneric();
//		request.setPropertyTobeAsked("PI_ID", null);
//		request.setPropertyTobeAsked("PI_CORREO_ELECTRONICO", null);
//		request.setPropertyTobeAsked("PI_TOKEN", token);
//
//		try {
//			ResponseGeneric response = consultaDao.consultarToken(request);
//			
//			return Optional.ofNullable((RefreshToken) ((ArrayList<?>)response.getPropertyAsked("P_OUT_TOKEN")).get(0));
//		
//		} catch (Exception e) {
//			return null;
//		}
//
//	}

	public RefreshToken createRefreshToken(JsonObject usuarioJSON) throws Exception {
		RefreshToken refreshToken = new RefreshToken();

//		RequestGeneric request = new RequestGeneric();
		Usuario user = new Gson().fromJson(usuarioJSON, Usuario.class);

		refreshToken.setUser(user);
		refreshToken.setExpiryDate(Instant.now().plusMillis(jwtRefreshExpirationMs));
		refreshToken.setToken(UUID.randomUUID().toString());

//		request.setPropertyTobeAsked("PI_ID", null);
//		request.setPropertyTobeAsked("PI_TOKEN", refreshToken.getToken());
//		request.setPropertyTobeAsked("PI_CORREO_ELECTRONICO", refreshToken.getUser().getCorreoElectronico());
//		request.setPropertyTobeAsked("PI_EXPIRE_DATE", refreshToken.getExpiryDate().getEpochSecond());
//
//		agregaDao.agregarActualizarToken(request);

		return refreshToken;
	}

	public RefreshToken verifyExpiration(RefreshToken token) {
		if (token.getExpiryDate().compareTo(Instant.now()) < 0) {
			
			throw new TokenRefreshException(token.getToken(), "Refresh token was expired. Please make a new signin request");
		}

		return token;
	}

//	public void deleteByUserId(String correoElectronico) {
//
//		RequestGeneric request = new RequestGeneric();
//		
//		request.setPropertyTobeAsked("PI_ID", null);
//		request.setPropertyTobeAsked("PI_TOKEN", null);
//		request.setPropertyTobeAsked("PI_USER", correoElectronico);
//		request.setPropertyTobeAsked("PI_EXPIRE_DATE", null);
//
//
//		try {
//			agregaDao.agregarActualizarToken(request);
//		} catch (Exception e) {
//			logger.error("Token delete error: {}", e.getMessage());
//		}
//		
//		
//	}

}
