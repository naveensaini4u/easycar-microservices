package com.naveen.easycar_auth.configuration;

import com.naveen.easycar_auth.entity.AppRole;
import com.naveen.easycar_auth.enums.RoleName;
import com.naveen.easycar_auth.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    public DataInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) {

        for (RoleName roleName : RoleName.values()) {

            roleRepository.findByName(roleName)
                    .orElseGet(() -> {
                        AppRole role = new AppRole();
                        role.setName(roleName);
                        return roleRepository.save(role);
                    });
        }
    }
}


