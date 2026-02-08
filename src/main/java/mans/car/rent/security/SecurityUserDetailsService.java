package mans.car.rent.security;

import lombok.RequiredArgsConstructor;
import mans.car.rent.repositories.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * @Author Karol Sochaj
 */
@Service
@RequiredArgsConstructor
public class SecurityUserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) {
        return userRepository.findWithRolesByName(username)
                .map(SecurityUserAdapter::new)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
