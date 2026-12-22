package pasarela.oauth2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig  extends WebSecurityConfigurerAdapter{
	@Autowired
	private SecuritySuccessHandler successHandler;
	
	@Autowired
	private JwtRequestFilter authenticationRequestFilter;
	
	public void configure(HttpSecurity http) throws Exception {
		
        http
        .csrf().disable()
        .authorizeRequests()
            .antMatchers("/auth/*", "/oauth2/**", "/login/oauth2/**", "/usuarios/create").permitAll() // endpoints OAuth2
            .anyRequest().authenticated()
        .and()
        .formLogin().disable()
        .httpBasic().disable()
        .addFilterBefore(authenticationRequestFilter, UsernamePasswordAuthenticationFilter.class)
        .oauth2Login()                            // activa OAuth2
            .successHandler(successHandler)       // tras éxito OAuth2
        .and()
        .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
	}

}
