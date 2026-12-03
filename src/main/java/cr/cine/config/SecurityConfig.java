package cr.cine.config;
import cr.cine.repository.*; 
import org.springframework.context.annotation.*; 
import org.springframework.security.config.annotation.web.builders.HttpSecurity; 
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; 
import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration

public class SecurityConfig {
    @Bean PasswordEncoder encoder(){
        return new BCryptPasswordEncoder();
    
    }
    
    @Bean UserDetailsService details(UsuarioRepository repo){
        return email->{var u=repo.findByEmail(email).orElseThrow(()->new UsernameNotFoundException(email));
        return User.withUsername(u.getEmail()).password(u.getPassword()).roles(u.getRol().getNombre()).disabled(!u.getActivo()).build();
        };
    }
    @Bean SecurityFilterChain security(HttpSecurity http)throws Exception{
        return http.authorizeHttpRequests
            (a->a.requestMatchers("/","/cartelera","/contacto","/registro","/login","/css/**","/error").permitAll().
                    requestMatchers("/admin/**").hasRole("ADMIN").
                    requestMatchers("/reservas/**").
                    hasRole("USUARIO").
                    anyRequest().
                    authenticated()).formLogin(f->f.loginPage("/login").defaultSuccessUrl("/destino",true)).logout(l->l.logoutSuccessUrl("/")).build();}}