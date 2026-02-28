package com.rrhh.employee_service.security;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;

public class JwtAuthenticationToken extends AbstractAuthenticationToken {

    private final JwtUser jwtUser;

    public JwtAuthenticationToken(JwtUser jwtUser) {
        super(List.of(new SimpleGrantedAuthority(jwtUser.getRole())));
        this.jwtUser = jwtUser;
        setAuthenticated(true);
    }

    @Override
    public Object getCredentials() { return null; }

    @Override
    public Object getPrincipal() { return jwtUser; }
}


























































































