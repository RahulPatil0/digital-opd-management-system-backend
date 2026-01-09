package com.healthcare.digitalopd.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserPrincipal implements UserDetails {

    private final Long userId;
    private final String role;
    private final Long hospitalId;
    private final String username;
    private final String password;
    private final boolean enabled;

    public CustomUserPrincipal(
            Long userId,
            String username,
            String password,
            String role,
            Long hospitalId,
            boolean enabled
    ) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.role = role;
        this.hospitalId = hospitalId;
        this.enabled = enabled;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getHospitalId() {
        return hospitalId;
    }

    public String getRole() {
        return role;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role));
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }
}
