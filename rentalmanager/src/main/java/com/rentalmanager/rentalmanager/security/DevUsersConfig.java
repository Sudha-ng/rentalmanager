package com.rentalmanager.rentalmanager.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class DevUsersConfig {

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        UserDetails owner = User.withUsername("owner1")
                .password(encoder.encode("Owner@123"))
                .roles("OWNER")
                .build();

        UserDetails tenant = User.withUsername("tenant1")
                .password(encoder.encode("Tenant@123"))
                .roles("TENANT")
                .build();

        return new InMemoryUserDetailsManager(owner, tenant);
    }
}
