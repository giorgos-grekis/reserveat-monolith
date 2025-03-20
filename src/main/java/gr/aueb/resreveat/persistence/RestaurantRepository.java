package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.Restaurant;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RestaurantRepository implements PanacheRepositoryBase<Restaurant, Integer> {

    public Restaurant findById(Integer id) {
        return find("id", id).firstResult();
    }
}