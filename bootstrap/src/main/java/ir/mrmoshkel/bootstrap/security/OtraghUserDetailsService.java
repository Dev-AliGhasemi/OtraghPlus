package ir.mrmoshkel.bootstrap.security;

import ir.mrmoshkel.common.infrastructure.persistence.user.entity.UserEntity;
import ir.mrmoshkel.common.infrastructure.persistence.user.repo.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component("otraghUserDetailsService")
public class OtraghUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public OtraghUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity userEntity = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(username));
        return new OtraghUserDetails(userEntity);
    }
}
