package gr.aueb.resreveat.service;

import gr.aueb.resreveat.domain.User;
import gr.aueb.resreveat.persistence.UserRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.NotAuthorizedException;

import java.util.List;
import java.util.Optional;


@RequestScoped
public class UserService {

    @Inject
    UserRepository userRepository;


    public List<User> superUserGetAllUsers(String username, String password) {
        //  Αν δεν δοθούν στοιχεία, απορρίπτουμε το αίτημα
        if (username == null || password == null) {
            throw new NotAuthorizedException("Missing username or password.");
        }

        //  Αν τα credentials δεν είναι "userUser"
        if (!"superUser".equals(username) || !"superUser".equals(password)) {
            throw new ForbiddenException("Access denied");
        }

        //  Αν είναι σωστά, επιστρέφουμε τη λίστα χρηστών
        return userRepository.findAllUsers();
    }


    public Optional<User> getUserByUsername(String username, String authUsername, String authPassword) {
        // Έλεγχος αν υπάρχουν στοιχεία σύνδεσης
        if (authUsername == null || authPassword == null) {
            throw new NotAuthorizedException("Missing username or password.");
        }

        // Αν τα credentials δεν είναι username == authUsername
        if (!username.equals(authUsername)) {
            throw new ForbiddenException("Access denied");
        }

        // Αν είναι σωστά, επιστρέφουμε τον χρήστη από τη βάση
        return userRepository.findByUsername(username);
    }





}
