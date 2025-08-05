package ve.com.seguroscaracas.curso.basico.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

@RequestMapping("/consulta")
@RestController
public class ConsultaController {

	@RequestMapping(method = RequestMethod.POST, path = "usuarios")
	public  ResponseEntity<?> getUsuarios(@RequestBody JsonObject body) throws Exception {
		JsonObject responseJSON = new JsonObject();
		JsonArray usuarios = new JsonArray();
		
		usuarios.add("{'codigo': 'POR', 'valor': 'PORTADA'}");
		usuarios.add("{'codigo': 'CUE', 'valor': 'CUERPO'}");
		
		responseJSON.add("usuarios", usuarios);
		
		return ResponseEntity.status(HttpStatus.OK).body(responseJSON);
		
	}
}
