package ve.com.seguroscaracas.curso.basico.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import ve.com.seguroscaracas.curso.basico.commons.resources.ApplicationProperties;
import ve.com.seguroscaracas.curso.basico.security.handler.CustomAuthenticationFailureHandler;
import ve.com.seguroscaracas.curso.basico.security.jwt.AuthEntryPointJwt;
import ve.com.seguroscaracas.curso.basico.security.jwt.AuthTokenFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true, jsr250Enabled = true)
public class WebSecurityConfig {
	
	@Bean
	public AuthEntryPointJwt unauthorizedHandler() {
		return new AuthEntryPointJwt();
	}
	@Bean
	public AuthTokenFilter authenticationJwtTokenFilter() {
		return new AuthTokenFilter();
	}
	@Bean
    public AuthenticationFailureHandler authenticationFailureHandler() {
        return new CustomAuthenticationFailureHandler();
    }
	
	@Bean(value = "propertyPlaceholderConfigurer")
	public ApplicationProperties applicationProperties() {
		ApplicationProperties app = new ApplicationProperties();
		Resource resource = new ClassPathResource("/resources/properties/application.properties");
		app.setLocation(resource);
		return app;
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	    http.csrf(AbstractHttpConfigurer::disable)
	      .authorizeHttpRequests(authorizationManagerRequestMatcherRegistry ->
	              authorizationManagerRequestMatcherRegistry
	              .requestMatchers("/auth/**").permitAll()
                  .anyRequest().authenticated())
	      .httpBasic(httpSecurityHttpBasicConfigurer -> {
              httpSecurityHttpBasicConfigurer.authenticationEntryPoint(unauthorizedHandler());
          })
	      .sessionManagement(httpSecuritySessionManagementConfigurer -> httpSecuritySessionManagementConfigurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
	    
	    http.addFilterBefore(authenticationJwtTokenFilter(), BasicAuthenticationFilter.class);

	    return http.build();
	}
	
	//.hasAnyRole("ADM")
}
