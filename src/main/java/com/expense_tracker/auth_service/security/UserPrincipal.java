package com.expense_tracker.auth_service.security;

import com.expense_tracker.auth_service.model.User;
import com.expense_tracker.auth_service.model.UserRole;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@RequiredArgsConstructor
public class UserPrincipal extends User implements UserDetails {
    @JsonIgnore
    private String userName;
    @JsonIgnore
    private String password;
    Collection<? extends GrantedAuthority> authorities;

    public UserPrincipal(User user){
        this.userName = user.getUserName();
        this.password = user.getPassword();
        List<GrantedAuthority> auths = new ArrayList<>();

        for(UserRole userRole : user.getUserRoles()){
            auths.add(new SimpleGrantedAuthority(userRole.getName().toUpperCase()));
        }
        this.authorities = auths;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return userName;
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

    @Override
    public boolean isEnabled() {
        return true;
    }

}
