package com.security.security.service;

import com.security.entity.User;
import com.security.repository.UserRepository;
import com.security.security.domain.PermissionCentricUserDetails;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@Slf4j
public class PermissionCentricUserDetailsService implements UserDetailsService {


    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(final String login) {
        log.debug("Authenticating {}", login);
        String lcLogin = login.toLowerCase();
        Optional<User> dbUser = userRepository.findByName(lcLogin);
        return dbUser
                .map(u -> {
                    List<GrantedAuthority> grantedRoles = u.getRoles().stream()
                            .map(role -> new SimpleGrantedAuthority(role.getName()))
                            .collect(Collectors.toList());
                    return new PermissionCentricUserDetails(lcLogin, u.getId(), u.getPasswordHash(),
                            grantedRoles, u.getRoles());
                })
                .orElseThrow(() -> new UsernameNotFoundException("No such user: " + lcLogin));
    }
}