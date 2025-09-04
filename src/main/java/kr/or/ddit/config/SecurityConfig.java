package kr.or.ddit.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.DelegatingAuthenticationEntryPoint;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.security.web.util.matcher.RequestMatcher;

import jakarta.servlet.DispatcherType;
import kr.or.ddit.service.impl.UserDetailServiceImpl;

@EnableWebSecurity(debug = false) // Spring Security 활성화
@Configuration
@EnableMethodSecurity // @PreAuthorize, @Secured 등 사용 가능
public class SecurityConfig {

    @Autowired
    DataSource datasource;

    @Autowired
    UserDetailServiceImpl userDetailServiceImpl;

    @Autowired
    private CustomAuthenticationSuccessHandler customAuthenticationSuccessHandler;

    // 1. 정적 리소스 보안 필터 무시
    @Bean
    public WebSecurityCustomizer configure() {
        return (web) -> web.ignoring().requestMatchers(
                "/static/**", "/js/**", "/css/**", "/images/**"
        );
    }

    // 2. HTTP 보안 설정
    @Bean
    protected SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .httpBasic(hbasic -> hbasic.disable())
            .headers(config -> config.frameOptions(customizer -> customizer.sameOrigin()))
            .authorizeHttpRequests(authz -> authz
                .dispatcherTypeMatchers(DispatcherType.FORWARD, DispatcherType.ASYNC).permitAll()
                .requestMatchers(
                        "/student/login", "/professor/login", "/school/login", "/admin/login",
                        "/user", "/error", "/adminlte/**"
                ).permitAll()
                .requestMatchers("/school/**").hasAnyRole("SCHOOL", "ADMIN")
                .requestMatchers("/professor/**").hasAnyRole("PROFESSOR", "ADMIN")
                .requestMatchers("/student/**").hasAnyRole("STUDENT", "ADMIN")
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .exceptionHandling(ex -> {
                var map = new java.util.LinkedHashMap<RequestMatcher, AuthenticationEntryPoint>();
                map.put(req -> req.getRequestURI().startsWith("/student/"),
                        new LoginUrlAuthenticationEntryPoint("/student/login"));
                map.put(req -> req.getRequestURI().startsWith("/professor/"),
                        new LoginUrlAuthenticationEntryPoint("/professor/login"));
                map.put(req -> req.getRequestURI().startsWith("/school/"),
                        new LoginUrlAuthenticationEntryPoint("/school/login"));
                map.put(req -> req.getRequestURI().startsWith("/admin/"),
                        new LoginUrlAuthenticationEntryPoint("/admin/login"));

                var delegating = new DelegatingAuthenticationEntryPoint(map);
                delegating.setDefaultEntryPoint(new LoginUrlAuthenticationEntryPoint("/login")); // 기본값
                ex.authenticationEntryPoint(delegating);
            })
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .successHandler(customAuthenticationSuccessHandler)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
            )
            .sessionManagement(session -> session
                .sessionFixation().migrateSession()
            );

        return http.build();
    }

    // 3. 인증 관리자 설정
    @Bean
    public AuthenticationManager authenticationManager(
            HttpSecurity http, BCryptPasswordEncoder bCryptPasswordEncoder,
            UserDetailsService detailsService) {

        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(this.userDetailServiceImpl);
        authProvider.setPasswordEncoder(bCryptPasswordEncoder);

        return new ProviderManager(authProvider);
    }

    // 4. 비밀번호 인코더
    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
