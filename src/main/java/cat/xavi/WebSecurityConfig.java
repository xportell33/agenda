package cat.xavi;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import lombok.extern.slf4j.Slf4j;

@Configuration
@EnableWebSecurity
@Slf4j
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

//    @Override
//    protected void configure(HttpSecurity httpSecurity) throws Exception {
//        httpSecurity.authorizeRequests()
//        				.antMatchers("/").permitAll();
//    }	
	
	@Override
    protected void configure(HttpSecurity http) throws Exception {
	    String[] staticResources  =  {
	            "/css/**",
	            "/img/**",
	            "/fonts/**",
	            "/js/**",
	        };
	    
        http
            .authorizeRequests()
	            .antMatchers(staticResources).permitAll()
	            .antMatchers("/elMeuFutbol").permitAll()
//            .antMatchers("/", "/home").permitAll()
                .anyRequest().permitAll()
//                .anyRequest().authenticated()
                .and()
            .formLogin()
                .loginPage("/login")
                .permitAll()
                .and()
            .logout()
                .permitAll();
    }

	@Bean
    @Override
    public UserDetailsService userDetailsService() {
		log.info("userDetailsService - Inici");
		UserDetails user =
       		 User.withDefaultPasswordEncoder().username("xavi").password("fcb").roles("USER").build();        		

        return new InMemoryUserDetailsManager(user);
    }
}