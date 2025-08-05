package ve.com.seguroscaracas.curso.basico.config;

import java.awt.image.BufferedImage;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.BufferedImageHttpMessageConverter;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.GsonHttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableWebMvc
public class WebConfig implements WebMvcConfigurer {

	@Override
    public void configureMessageConverters(List<HttpMessageConverter<?>> messageConverters) {
        messageConverters.add(createImageHttpMessageConverter());
        messageConverters.add(createJsonHttpMessageConverter());
    }
	
	@Override
	public void addCorsMappings(CorsRegistry registry) {
		registry.addMapping("/auth/**").allowedOrigins("*");
	}
	
	@Bean
	public HttpMessageConverter<BufferedImage> createImageHttpMessageConverter() {
	    return new BufferedImageHttpMessageConverter();
	}
	
	@Bean
	public HttpMessageConverter<?> createJsonHttpMessageConverter() {
	    return new GsonHttpMessageConverter();
	}
	
	@Bean
	public MappingJackson2HttpMessageConverter createJSONArrayHttpMessageConverter() {
	    return new MappingJackson2HttpMessageConverter();
	}

 
}