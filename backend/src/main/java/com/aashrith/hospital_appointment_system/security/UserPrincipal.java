package com.aashrith.hospital_appointment_system.security;

import com.aashrith.hospital_appointment_system.entity.User;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Getter
public class UserPrincipal implements UserDetails {

    private final User user;

    public UserPrincipal(User user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return List.of(

                new SimpleGrantedAuthority(

                        user.getRole().name()

                )

        );

    }

    @Override
    public String getPassword() {

        return user.getPassword();

    }

    @Override
    public String getUsername() {

        return user.getEmail();

    }

    @Override
    public boolean isAccountNonExpired() {

        return user.getAccountNonExpired();

    }

    @Override
    public boolean isAccountNonLocked() {

        return user.getAccountNonLocked();

    }

    @Override
    public boolean isCredentialsNonExpired() {

        return user.getCredentialsNonExpired();

    }

    @Override
    public boolean isEnabled() {

        return user.getEnabled();

    }

}