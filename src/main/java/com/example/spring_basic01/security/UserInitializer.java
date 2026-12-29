package com.example.spring_basic01.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserInitializer implements CommandLineRunner {
  private final AppUserRepository repository;
  private final PasswordEncoder encoder;
  private final String adminPassword;
  private final String userPassword;

  public UserInitializer(AppUserRepository repository, PasswordEncoder encoder,
      @Value("${APP_ADMIN_PASSWORD}") String adminPassword,
      @Value("${APP_USER_PASSWORD}") String userPassword) {
    this.repository = repository;
    this.encoder = encoder;
    this.adminPassword = adminPassword;
    this.userPassword = userPassword;
  }

  @Override
  public void run(String... args) {
    create("admin", adminPassword, "ADMIN");
    create("user", userPassword, "USER");
  }

  private void create(String username, String password, String role) {
    if (repository.findByUsername(username).isPresent()) {
      return; // 登録済みなら何もしない
    }
    AppUser user = new AppUser();
    user.setUsername(username);
    user.setPassword(encoder.encode(password));
    user.setRole(role);
    repository.save(user);
  }
}
