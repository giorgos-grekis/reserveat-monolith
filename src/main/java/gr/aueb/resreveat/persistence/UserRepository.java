package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.FloorManager;
import gr.aueb.resreveat.domain.Owner;
import gr.aueb.resreveat.domain.User;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.RequestScoped;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;


@RequestScoped
public class UserRepository  implements PanacheRepositoryBase<User, String> {
    public List<User> findAllUsers() {
        return listAll();
    }

    @Transactional
    public User findManagerByUsername(String username) {
        Optional<User> user = find("select fm from FloorManager fm where fm.username = :username",
                Parameters.with("username", username))
                .singleResultOptional();

        return user.orElse(null);
    }

    public Optional<User> findByUsername(String username) {
        return find("username", username).firstResultOptional();
    }


    @Transactional
    public User findOwnerByUsername(String username) {
        Optional<User> user = find("select o from Owner o where o.username = :username",
                Parameters.with("username", username))
                .singleResultOptional();

        return user.orElse(null);
    }
}
