package com.github.leo_morikio.springmural2026;

import com.github.leo_morikio.springmural2026.Repositories.UserRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringMural2026Application {

    public static void main(String[] args) {
        var context = SpringApplication.run(SpringMural2026Application.class, args);

        var userRepository = context.getBean(UserRepository.class);
        if (userRepository.count() == 0) {	// sem usuários, adiciona alguns
            userRepository.save("admin", "admin", "ADMIN");
            userRepository.save("user", "user", "USER");
        }
    }
}
