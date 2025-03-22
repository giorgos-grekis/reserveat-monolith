package gr.aueb.resreveat.service;

import gr.aueb.resreveat.domain.User;
import gr.aueb.resreveat.dto.LoginRequest;
import gr.aueb.resreveat.persistence.UserRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.NotAuthorizedException;

import java.util.Optional;

@ApplicationScoped
public class AuthService {
    @Inject
    UserRepository userRepository;

    public User authenticate(LoginRequest request) {
        Optional<User> userOpt = userRepository.findByUsername(request.username);

        if (userOpt.isEmpty() || !userOpt.get().getPassword().equals(request.password)) {
            throw new NotAuthorizedException("Invalid username or password");
        }

        return userOpt.get();
    }
}
