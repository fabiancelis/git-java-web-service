package ve.com.seguroscaracas.curso.basico.security.services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import ve.com.seguroscaracas.curso.basico.commons.domain.Usuario;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

//	@Autowired
//	ConsultaDao consultaDao;
	
	@Override
	public UserDetails loadUserByUsername(String correoElectronico) throws UsernameNotFoundException {
		
		Usuario user;
//		RequestGeneric request = new RequestGeneric();
//		request.setPropertyTobeAsked("PI_ID", null);
//		request.setPropertyTobeAsked("PI_CORREO_ELECTRONICO", correoElectronico);
//		request.setPropertyTobeAsked("PI_CLAVE", null);
		
		try {
//			ResponseGeneric response = consultaDao.consultarUsuario(request);
			
//			List<?> outList = ((ArrayList<?>)response.getPropertyAsked("PI_OUT_JSON"));
			
			JsonObject	usuarioJSON = new Gson().fromJson("[{permisos: []}]", JsonArray.class).get(0).getAsJsonObject();
			
			user = new Gson().fromJson(usuarioJSON, Usuario.class);
		} catch (Exception e) {
			throw new UsernameNotFoundException("Usuario no encontrado con el nombre de usuario "+ correoElectronico);
		}
		
		return UserDetailsImpl.build(user);
	}

}
