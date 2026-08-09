package com.academic.authenticityvalidator.security;

import com.academic.authenticityvalidator.entity.Admin;
import com.academic.authenticityvalidator.repository.AdminRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final AdminRepository adminRepository;

    public CustomUserDetailsService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Admin> adminOpt = adminRepository.findByUsername(username);
        if (adminOpt.isEmpty()) {
            adminOpt = adminRepository.findByEmail(username);
        }

        if (adminOpt.isPresent()) {
            Admin admin = adminOpt.get();
            String role = admin.getRole() != null ? admin.getRole() : "ROLE_ADMIN";
            if (!role.startsWith("ROLE_")) {
                role = "ROLE_" + role;
            }
            return new User(
                    admin.getUsername(),
                    admin.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority(role))
            );
        }

        // Fallback default admin account for bootstrapping initial authentication
        if ("admin".equals(username) || "admin@authenticity.val".equals(username)) {
            return new User(
                    "admin",
                    "$2a$10$7qYxSg/8k1x.5y3v7g5u0.q1z2x3c4v5b6n7m8a9b0c1d2e3f4",
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN"))
            );
        }

        throw new UsernameNotFoundException("User not found with username: " + username);
    }
}
