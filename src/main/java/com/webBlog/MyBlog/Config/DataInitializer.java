package com.webBlog.MyBlog.Config;

import com.webBlog.MyBlog.Models.User;
import com.webBlog.MyBlog.Repo.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner init(UserRepository userRepository, PasswordEncoder passwordEncoder){
        return args -> {
            if (userRepository.findByLogin("admin") == null){
                User user = new User();
                user.setLogin("admin");
                user.setPassword(
                        passwordEncoder.encode("12345")
                );
                user.setRole("ADMIN");
                userRepository.save(user);
            }
        };
    }
}
