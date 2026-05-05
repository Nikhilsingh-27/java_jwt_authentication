package com.example.Product.controller;

import com.example.Product.dto.UserDTO;
import com.example.Product.dto.UserRegistrationDTO;
import com.example.Product.entity.User;
import com.example.Product.security.JwtUtil;
import com.example.Product.service.MyUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private MyUserDetailsService userDetailsService;

    @PostMapping("/register")
    public User register(@RequestBody UserRegistrationDTO user){
        return userDetailsService.createUser(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody UserDTO user){
        Authentication authentication= authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getPassword()
                ));
        SecurityContextHolder.getContext().setAuthentication(authentication);

        List<String> roles = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();

        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());

        return jwtUtil.generateToken(userDetails.getUsername(),roles);

    }

    // --- Example of Method-Level Restriction ---
    // Only users with 'ROLE_SELLER' can access this
    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @GetMapping("/seller-data")
    public String getSellerData() {
        return "This is sensitive seller-only data.";
    }

    // --- Example of Multiple Roles (Method-Level) ---
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_SELLER')")
    @GetMapping("/shared-data")
    public String getSharedData() {
        return "This data is accessible by both Admins and Sellers.";
    }

}
