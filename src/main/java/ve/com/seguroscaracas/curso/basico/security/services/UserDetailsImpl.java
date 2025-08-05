package ve.com.seguroscaracas.curso.basico.security.services;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import ve.com.seguroscaracas.curso.basico.commons.domain.Usuario;

public class UserDetailsImpl implements UserDetails {

	private static final long serialVersionUID = 1L;
	private int id;
	private String nombreUsuario;
	private String correoElectronico;
	private String telefono;
	private String codigoPerfil;
	private Collection<? extends GrantedAuthority> authorities;
	
	public UserDetailsImpl(int id, String nombreUsuario, String correoElectronico, String telefono, String codigoPerfil,
			Collection<? extends GrantedAuthority> authorities) {
		this.id = id;
		this.nombreUsuario  = nombreUsuario;
		this.correoElectronico = correoElectronico;
		this.telefono = telefono;
		this.codigoPerfil = codigoPerfil;
		this.authorities = authorities;
	}
	public static UserDetailsImpl build(Usuario user) {
		List<GrantedAuthority> authorities = 
				user.getPermisos().stream()
				.map(permiso -> new SimpleGrantedAuthority(permiso.getCodigo_permiso()))
				.collect(Collectors.toList());
		
		return new UserDetailsImpl(
				user.getId(),
				user.getNombreUsuario(), 
				user.getCorreoElectronico(),
				user.getTelefono(), 
				user.getCodigoPerfil(),
				authorities);
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return authorities;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}
	
	public void setAuthorities(Collection<? extends GrantedAuthority> authorities) {
		this.authorities = authorities;
	}
	public String getNombreUsuario() {
		return nombreUsuario;
	}
	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}
	public String getCorreoElectronico() {
		return correoElectronico;
	}
	public void setCorreoElectronico(String correoElectronico) {
		this.correoElectronico = correoElectronico;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getCodigoPerfil() {
		return codigoPerfil;
	}
	public void setCodigoPerfil(String codigoPerfil) {
		this.codigoPerfil = codigoPerfil;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	@Override
	public String getPassword() {
		return null;
	}
	@Override
	public String getUsername() {
		return this.getCorreoElectronico();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	

}
