package com.example.spring_basic01.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

  @Bean
  SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    // http.authorizeHttpRequests(auth -> auth.requestMatchers("/hello").permitAll() // ログイン不要
    // .anyRequest().authenticated()) // それ以外は必要
    // .formLogin(form -> form.defaultSuccessUrl("/products"))
    // .logout(logout -> logout.logoutSuccessUrl("/login?logout"));
    // return http.build();
    http.authorizeHttpRequests(auth -> auth.requestMatchers("/hello").permitAll()
        .requestMatchers("/products/new", "/products/*/edit").hasRole("ADMIN")
        .requestMatchers(HttpMethod.POST, "/products/**").hasRole("ADMIN").anyRequest()
        .authenticated()).formLogin(form -> form.defaultSuccessUrl("/products", true) // 常に/productsへ
            .permitAll())
        .logout(logout -> logout.logoutSuccessUrl("/login?logout").permitAll());

    return http.build();
  }

  @Bean
  PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  @Order(1) // 画面用より先に判定する
  SecurityFilterChain apiFilterChain(HttpSecurity http) throws Exception {
    http.securityMatcher("/api/**")
        .authorizeHttpRequests(auth -> auth.requestMatchers(HttpMethod.GET, "/api/**")
            .authenticated().anyRequest().hasRole("ADMIN"))
        .httpBasic(Customizer.withDefaults())
        .sessionManagement(
            session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .csrf(csrf -> csrf.disable());
    return http.build();
  }
}
