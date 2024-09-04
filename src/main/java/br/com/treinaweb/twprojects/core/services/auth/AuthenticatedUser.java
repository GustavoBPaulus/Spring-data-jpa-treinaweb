package br.com.treinaweb.twprojects.core.services.auth;

import br.com.treinaweb.twprojects.core.models.Employee;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
@Getter
@RequiredArgsConstructor
public class AuthenticatedUser implements UserDetails {
    private final Employee employee;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        var authority = employee.getPosition().getName().equalsIgnoreCase("Gerente de Projetos")
                ? Authority.ADMIN : Authority.USER;

        return AuthorityUtils.createAuthorityList(authority.name());
    }

    @Override
    public String getPassword() {
        return employee.getPassword();
    }

    @Override
    public String getUsername() {
        return employee.getEmail();
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return employee.getResignationDate() == null;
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
