package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.User;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.RequestScoped;

import java.util.List;
import java.util.Optional;


@RequestScoped
public class UserRepository  implements PanacheRepositoryBase<User, String> {
    public List<User> findAllUsers() {
        return listAll();
    }


    public Optional<User> findByUsername(String username) {
        return find("username", username).firstResultOptional();
    }



}
