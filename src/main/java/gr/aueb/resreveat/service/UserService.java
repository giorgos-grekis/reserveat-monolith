package gr.aueb.resreveat.service;

import gr.aueb.resreveat.domain.User;
import gr.aueb.resreveat.persistence.UserRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;

import java.util.List;


@RequestScoped
public class UserService {
    @Inject
    UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAllUsers();
    }
}
