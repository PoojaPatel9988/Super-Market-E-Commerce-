package com.example.superMarketComplete.config;

import java.util.Set;



import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.superMarketComplete.model.Role;
import com.example.superMarketComplete.model.User;
import com.example.superMarketComplete.repo.RoleRepository;
import com.example.superMarketComplete.repo.UserRepository;

@Component
public class DataInitilizer implements CommandLineRunner {

    @Autowired RoleRepository roleRepo;
    @Autowired UserRepository userRepo;
    @Autowired PasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception {
        if (roleRepo.findByName("ROLE_ADMIN").isEmpty()) {
            Role r = new Role();
            r.setName("ROLE_ADMIN");
            roleRepo.save(r);
        }
        if (roleRepo.findByName("ROLE_SELLER").isEmpty()) {
            Role r = new Role();
            r.setName("ROLE_SELLER");
            roleRepo.save(r);
        }
        if (roleRepo.findByName("ROLE_BUYER").isEmpty()) {
            Role r = new Role();
            r.setName("ROLE_BUYER");
            roleRepo.save(r);
        }

        if (userRepo.findByUsername("admin").isEmpty()) {
            User u = new User();
            u.setUsername("admin");
            u.setEmail("admin@example.com");
            u.setPassword(encoder.encode("Admin@123"));
            u.setRoles(Set.of(roleRepo.findByName("ROLE_ADMIN").get()));
            userRepo.save(u);
        }
    }

}
