package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.Restaurant;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.NoResultException;

@ApplicationScoped
public class RestaurantRepository implements PanacheRepositoryBase<Restaurant, Integer> {

    public Restaurant findById(Integer id) {
        PanacheQuery<Restaurant> query = find("id", id);

        try {
            return query.singleResult();
        } catch(NoResultException ex) {
            return null;
        }
    }
}