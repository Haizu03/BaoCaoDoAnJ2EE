package com.ume.petsalon.config;

import com.ume.petsalon.entity.User;
import com.ume.petsalon.repository.UserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Collections;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;
    private final UserRepository userRepository;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/home", "/products/**", "/services/**", "/pets/**",
                                "/contact", "/about", "/login", "/do-login", "/register", "/css/**", "/js/**",
                                "/images/**", "/uploads/**", "/assets/**", "/api/auth/**", "/api/chat",
                                "/ai-recognition", "/api/ai-recognition/**", "/error",
                                "/oauth2/**", "/login/oauth2/**")
                        .permitAll()
                        // Chỉ ADMIN mới được quản lý người dùng, khuyến mãi, báo cáo, liên hệ, cài đặt,
                        // đánh giá
                        .requestMatchers("/admin/users/**", "/admin/promotions/**",
                                "/admin/reports/**", "/admin/contacts/**",
                                "/admin/settings/**", "/admin/reviews/**")
                        .hasAuthority("ADMIN")
                        // Nhân viên và Admin đều được truy cập các trang admin còn lại
                        .requestMatchers("/admin/**").hasAnyAuthority("ADMIN", "STAFF")
                        .requestMatchers("/profile/**", "/my-orders/**", "/my-appointments/**",
                                "/my-pets/**", "/booking/**", "/checkout/**", "/cart/**")
                        .authenticated()
                        .anyRequest().authenticated())
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/do-login")
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .successHandler(loginSuccessHandler())
                        .failureUrl("/login?error=true")
                        .permitAll())
                .oauth2Login(oauth2 -> oauth2
                        .loginPage("/login")
                        .userInfoEndpoint(userInfo -> userInfo
                                .userService(oauth2UserService()))
                        .successHandler(oauth2LoginSuccessHandler()))
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll());

        return http.build();
    }

    @Bean
    public AuthenticationSuccessHandler loginSuccessHandler() {
        return (request, response, authentication) -> {
            HttpSession session = request.getSession();
            String email = authentication.getName();
            User user = userDetailsService.getUserByEmail(email);
            session.setAttribute("currentUser", user);
            if (user.getRole() == User.Role.ADMIN || user.getRole() == User.Role.STAFF) {
                response.sendRedirect("/admin/dashboard");
            } else {
                String redirectUrl = (String) session.getAttribute("redirectAfterLogin");
                if (redirectUrl != null) {
                    session.removeAttribute("redirectAfterLogin");
                    response.sendRedirect(redirectUrl);
                } else {
                    response.sendRedirect("/");
                }
            }
        };
    }

    @Bean
    public OAuth2UserService<OAuth2UserRequest, OAuth2User> oauth2UserService() {
        return new DefaultOAuth2UserService();
    }

    @Bean
    public AuthenticationSuccessHandler oauth2LoginSuccessHandler() {
        return new AuthenticationSuccessHandler() {
            @Override
            public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                    Authentication authentication) throws IOException, ServletException {
                OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
                String email = oAuth2User.getAttribute("email");
                String name = oAuth2User.getAttribute("name");
                String picture = oAuth2User.getAttribute("picture");

                User user = userRepository.findByEmail(email).orElse(null);
                if (user == null) {
                    // Tạo tài khoản mới từ Google
                    user = User.builder()
                            .email(email)
                            .fullName(name != null ? name : email)
                            .password("") // Không cần password cho Google login
                            .role(User.Role.CUSTOMER)
                            .provider("GOOGLE")
                            .avatarUrl(picture)
                            .isActive(true)
                            .build();
                    userRepository.save(user);
                } else {
                    // Cập nhật thông tin nếu cần
                    if (user.getProvider() == null) {
                        user.setProvider("GOOGLE");
                    }
                    if (picture != null && user.getAvatarUrl() == null) {
                        user.setAvatarUrl(picture);
                    }
                    userRepository.save(user);
                }

                HttpSession session = request.getSession();
                session.setAttribute("currentUser", user);

                if (user.getRole() == User.Role.ADMIN || user.getRole() == User.Role.STAFF) {
                    response.sendRedirect("/admin/dashboard");
                } else {
                    String redirectUrl = (String) session.getAttribute("redirectAfterLogin");
                    if (redirectUrl != null) {
                        session.removeAttribute("redirectAfterLogin");
                        response.sendRedirect(redirectUrl);
                    } else {
                        response.sendRedirect("/");
                    }
                }
            }
        };
    }

    @Component
    @RequiredArgsConstructor
    public static class CustomUserDetailsService implements UserDetailsService {
        private final UserRepository userRepository;

        @Override
        public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy tài khoản: " + email));
            if (!user.isActive()) {
                throw new UsernameNotFoundException("Tài khoản đã bị khóa");
            }
            return new org.springframework.security.core.userdetails.User(
                    user.getEmail(),
                    user.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority(user.getRole().name())));
        }

        public User getUserByEmail(String email) {
            return userRepository.findByEmail(email).orElse(null);
        }
    }
}
