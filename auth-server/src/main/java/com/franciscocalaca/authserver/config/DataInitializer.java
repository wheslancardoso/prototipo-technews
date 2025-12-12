package com.franciscocalaca.authserver.config;

import com.franciscocalaca.authserver.model.User;
import com.franciscocalaca.authserver.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Limpa usuários existentes
            userRepository.deleteAll();

            // Cria usuários de teste
            String encodedPassword = passwordEncoder.encode("123456");

            User admin = new User("admin", encodedPassword, "ROLE_ADMIN,ROLE_USER");
            userRepository.save(admin);
            System.out.println("✅ Usuário 'admin' criado com senha '123456'");

            User user = new User("user", encodedPassword, "ROLE_USER");
            userRepository.save(user);
            System.out.println("✅ Usuário 'user' criado com senha '123456'");

            User dentista = new User("dentista", encodedPassword, "ROLE_DENTISTA,ROLE_USER");
            userRepository.save(dentista);
            System.out.println("✅ Usuário 'dentista' criado com senha '123456'");

            System.out.println("\n📋 Total de usuários: " + userRepository.count());
        };
    }
}
