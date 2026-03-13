package com.naveen.easycar_auth.service;

import com.naveen.easycar_auth.dto.RegisterRequest;
import com.naveen.easycar_auth.entity.AppRole;
import com.naveen.easycar_auth.entity.Customer;
import com.naveen.easycar_auth.entity.User;
import com.naveen.easycar_auth.enums.RoleName;
import com.naveen.easycar_auth.repository.CustomerRepository;
import com.naveen.easycar_auth.repository.RoleRepository;
import com.naveen.easycar_auth.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class RegisterService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterService(
            UserRepository userRepository,
            RoleRepository roleRepository,
            CustomerRepository customerRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }

        AppRole role = roleRepository.findByName(request.getRole())
                .orElseThrow(() ->
                        new IllegalStateException("Role not found")
                );

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );
        user.getRoles().add(role);

        userRepository.save(user);

        // Only create Customer profile if role = CUSTOMER
        if (request.getRole() == RoleName.ROLE_CUSTOMER) {

            Customer customer = new Customer();
            customer.setFullName(request.getFullName());
            customer.setPhone(request.getPhone());
            customer.setDocumentId(request.getDocumentId());
            customer.setUser(user);
            customer.setEmail(request.getEmail());

            customerRepository.save(customer);
        }
    }
}
