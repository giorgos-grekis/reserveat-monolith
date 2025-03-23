package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.FloorManager;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.RequestScoped;
import jakarta.persistence.NoResultException;


@RequestScoped
public class FloorManagerRepository implements PanacheRepositoryBase<FloorManager, String> {

    public FloorManager findByUsername(String username) {
        PanacheQuery<FloorManager> query = find("username", username);

        try {
            return query.singleResult();
        } catch(NoResultException ex) {
            return null;
        }

    }
}
