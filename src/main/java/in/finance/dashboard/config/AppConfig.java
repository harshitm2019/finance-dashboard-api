package in.finance.dashboard.config;

import in.finance.dashboard.entity.User;
import in.finance.dashboard.enums.Role;
import in.finance.dashboard.enums.Status;
import in.finance.dashboard.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AppConfig {

    @Bean
    public CommandLineRunner init(UserRepository userRepository,
                                  PasswordEncoder passwordEncoder,
                                  AdminConfigProperties adminConfigProperties) {
        return args -> {

            // check if admin already exists
            if (userRepository.findByEmail(adminConfigProperties.getEmail()).isEmpty()) {

                User admin = new User();
                admin.setName(adminConfigProperties.getName());
                admin.setEmail(adminConfigProperties.getEmail());
                admin.setPassword(passwordEncoder.encode(adminConfigProperties.getPassword()));
                admin.setRole(Role.ADMIN);
                admin.setStatus(Status.ACTIVE);

                userRepository.save(admin);

                System.out.println("Default Admin Created");
            }
        };
    }
}