package uz.pdp.warehouse.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SpringSecurity {


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(AbstractHttpConfigurer::disable)
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login", "/login**")
                        .permitAll()
                        .anyRequest().fullyAuthenticated()
                ).userDetailsService(userDetailsService());

        http.httpBasic();

//        http.formLogin(loginConfigurer -> {
//            loginConfigurer.loginPage("/user/login");
//            loginConfigurer.failureUrl("/user/login?error=true");
//            loginConfigurer.usernameParameter("username");
//            loginConfigurer.passwordParameter("password");
//            loginConfigurer.defaultSuccessUrl("/sale", true);
//        });


        return http.build();
    }


    @Bean
    public UserDetailsService userDetailsService() {

        UserDetails user = User
                .withDefaultPasswordEncoder()
                .username("admin")
                .password("123")
                .roles("USER").build();

        return new InMemoryUserDetailsManager(user);

    }
}
