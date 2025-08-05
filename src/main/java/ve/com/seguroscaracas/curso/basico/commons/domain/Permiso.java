package ve.com.seguroscaracas.curso.basico.commons.domain;

import java.io.Serializable;

public class Permiso implements Serializable
{
	/**
	 * Serial generado aleatoriamente
	 */
	private static final long serialVersionUID = -6475463243710465517L;
	private int id;
	private String nombre_permiso;
	private String codigo_permiso;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNombre_permiso() {
		return nombre_permiso;
	}
	public void setNombre_permiso(String nombre_permiso) {
		this.nombre_permiso = nombre_permiso;
	}
	public String getCodigo_permiso() {
		return codigo_permiso;
	}
	public void setCodigo_permiso(String codigo_permiso) {
		this.codigo_permiso = codigo_permiso;
	}
	
}
