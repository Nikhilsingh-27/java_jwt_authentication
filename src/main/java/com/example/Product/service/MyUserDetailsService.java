package com.example.Product.service;

import com.example.Product.dto.UserRegistrationDTO;
import com.example.Product.entity.Role;
import com.example.Product.entity.User;
import com.example.Product.repository.RoleRepository;
import com.example.Product.repository.UserRespository;
import com.example.Product.security.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MyUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRespository userRespository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User createUser(UserRegistrationDTO registrationDTO){
        User user = new User();
        user.setUsername(registrationDTO.getUsername());
        user.setPassword(passwordEncoder.encode(registrationDTO.getPassword()));

        java.util.Set<Role> roles = new java.util.HashSet<>();
        if (registrationDTO.getRoles() != null) {
            for (String roleName : registrationDTO.getRoles()) {
                Role role = roleRepository.findByName(roleName)
                        .orElseGet(() -> {
                            Role newRole = new Role();
                            newRole.setName(roleName);
                            return roleRepository.save(newRole);
                        });
                roles.add(role);
            }
        }
        user.setRoles(roles);

        return userRespository.save(user);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<User>user = userRespository.findByUsername(username);
        if(user.isEmpty())throw new UsernameNotFoundException("User not found!");
        return new UserPrincipal(user.get());
    }


}
