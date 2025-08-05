package ve.com.seguroscaracas.curso.basico.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import ve.com.seguroscaracas.curso.basico.commons.domain.RefreshToken;
import ve.com.seguroscaracas.curso.basico.security.jwt.JwtUtils;
import ve.com.seguroscaracas.curso.basico.security.services.RefreshTokenService;

@RequestMapping("/auth")
@RestController
public class AuthenticaController {
	
	@Autowired
	JwtUtils jwtUtils;
	
	@Autowired
	RefreshTokenService refreshTokenService;

	@RequestMapping(method = RequestMethod.POST, path = "login")
	public  ResponseEntity<?> login(@RequestBody JsonObject body) throws Exception {
		
		JsonObject responseJSON = new JsonObject();
		JsonObject usuario = new JsonObject();
		JsonArray permisos = new JsonArray();
		JsonObject permiso = new JsonObject();
		permisos.add("{codigo: 'POR', valor: 'PORTADA'}");
		permisos.add("{codigo: 'CUE', valor: 'CUERPO'}");
		responseJSON.add("usuario", usuario);
		responseJSON.add("persmisos", permisos);
		
		String jwt = jwtUtils.generateJwtToken("usuario@correo.com");
		
		RefreshToken refreshToken = refreshTokenService.createRefreshToken(usuario);
		
		usuario.addProperty("jwt", jwt);
		usuario.addProperty("refreshToken", refreshToken.getToken());
		
		responseJSON.addProperty("success", true);
		responseJSON.addProperty("response", usuario.toString());
		responseJSON.addProperty("jwt", jwt);
		responseJSON.addProperty("redirect", "pages/dashboard");
		responseJSON.addProperty("refreshToken", refreshToken.getToken());
		
		
		return new ResponseEntity<>(responseJSON, HttpStatus.OK);
	}
}
