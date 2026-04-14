package com.example.javaspringproject.service;
import com.example.javaspringproject.entity.Permission;
import com.example.javaspringproject.entity.User;
import com.example.javaspringproject.repository.PermissionRepository;
import com.example.javaspringproject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PermissionRepository permissionRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with email: " + username);
        }
        return user;
    }

    public User registr(User model) {
        if (userRepository.findByUsername(model.getUsername()) != null) {
            throw new IllegalArgumentException("User with this email already exists");
        }
        model.setPassword(passwordEncoder.encode(model.getPassword()));

        Permission userRole = permissionRepository.findByName("ROLE_USER");
        if (userRole == null) {
            throw new IllegalStateException("ROLE_USER permission not found in DB");
        }

        model.setPermissions(List.of(userRole));
        return userRepository.save(model);

    }
    public User registerAdmin(User model) {
        if(userRepository.findByUsername(model.getUsername()) != null) {
            throw new IllegalArgumentException("User already exists");
        }
        model.setPassword(passwordEncoder.encode(model.getPassword()));
        Permission adminRole = permissionRepository.findByName("ROLE_ADMIN");
        if(adminRole == null) {
            throw new IllegalStateException("ROLE_ADMIN not found in DB");
        }
        model.setPermissions(List.of(adminRole));
        return userRepository.save(model);
    }

}