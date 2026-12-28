package com.techcycle.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfiguration {
/*
 * Declare a spring bean to customize the entry point of the Spring Security - Spring sec filter chain
 */
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http)
	{
		/*HttpSecurity -builder | provider for  SecurityFilterChain
		 */
		//1. Disable CSRF protection
		http.csrf(csrf -> csrf.disable());
		//2. Disable HttpSession creation(to tell Spring security - not to use HttpSession object to get authentication details)
		http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		//3. Configure authorization rules
		//3.1 Allow public access to swagger end points
		http.authorizeHttpRequests(request -> request
				// Swagger is public
				.requestMatchers("/v3/api-docs/**", "/swagger-ui/**").permitAll()
				// register and sign in are public
				.requestMatchers(HttpMethod.POST, "/users/register", "/users/signin").permitAll()
				// TODO: add rules per module here (products, enquiries, orders ...)
				// everything else needs authentication
				.anyRequest().authenticated());

		return http.build();//returns configured spring sec filter chain
		
	}
	/*
	 * Configure BcryptPasswordEncoder as a spring bean
	 * - to provide default password encoder
	 */
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	/*
	 * Configure Spring sec supplied AuthenticationManager as a spring bean 
	 * - so that it can be injected as a dependency in other spring bean (UserService)
	 * Use AuthenticationConfiguration - as a method argument to get auth manager
	 */
	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration config) {
		return config.getAuthenticationManager();
	}
}
