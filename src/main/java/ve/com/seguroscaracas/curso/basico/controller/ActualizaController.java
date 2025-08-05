package ve.com.seguroscaracas.curso.basico.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.JsonObject;

@RequestMapping("/actualiza")
@RestController
public class ActualizaController {

	public  ResponseEntity<?> insertUsuario(@RequestBody JsonObject body) throws Exception {
		
		JsonObject responseJSON = new JsonObject();
		
		
		return ResponseEntity.status(HttpStatus.OK).body(responseJSON);
	}
}
