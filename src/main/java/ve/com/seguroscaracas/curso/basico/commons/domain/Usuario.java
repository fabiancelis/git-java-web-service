package ve.com.seguroscaracas.curso.basico.commons.domain;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;;

/**
 * Usuario.java
 * @descripcion Entidad Referente a los Usuarios de las aseguradora
 * @version 1.0
 * 24 de nov. de 2017
 * @author lreyes
 */

@JsonIgnoreProperties(ignoreUnknown = true)
public class Usuario implements Comparable<Usuario>{
	
	/**
	 * 
	 * Clase para el manejo de los usuarios del sistema 
	 * @author lreyes
	 * 
	 */
//	private static final long serialVersionUID = -8287252355865909467L;

	private int id;
	private String nombreUsuario;
	private String correo_electronico;
	private String telefono;
	private String perfilId;
	private String codigo_perfil;
	private String estatusId;
	private List<Permiso> permisos;
	
	@Override
	public int compareTo(Usuario o) {
		return this.correo_electronico == o.correo_electronico ? 1 : 0;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public String getCorreoElectronico() {
		return correo_electronico;
	}

	public void setCorreoElectronico(String correoElectronico) {
		this.correo_electronico = correoElectronico;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getPerfilId() {
		return perfilId;
	}

	public void setPerfilId(String perfilId) {
		this.perfilId = perfilId;
	}

	public String getCodigoPerfil() {
		return codigo_perfil;
	}

	public void setCodigoPerfil(String codigoPerfil) {
		this.codigo_perfil = codigoPerfil;
	}

	public String getEstatusId() {
		return estatusId;
	}

	public void setEstatusId(String estatusId) {
		this.estatusId = estatusId;
	}

	public List<Permiso> getPermisos() {
		return permisos;
	}

	public void setPermisos(List<Permiso> permisos) {
		this.permisos = permisos;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
}
