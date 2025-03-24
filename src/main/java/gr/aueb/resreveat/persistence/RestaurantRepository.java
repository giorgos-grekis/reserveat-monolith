package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.Restaurant;
import gr.aueb.resreveat.domain.Schedule;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@RequestScoped
public class RestaurantRepository implements PanacheRepositoryBase<Restaurant, Integer> {

    @Transactional
    public Restaurant findRestaurantById(Integer id) {
        Optional<Restaurant> restaurant = find("select r from Restaurant r where r.id = :id",
                Parameters.with("id", id))
                .singleResultOptional();

        return restaurant.orElse(null);
    }

    @Transactional
    public List<Restaurant> findAllRestaurants(){
        return find("select r from Restaurant r").list();
    }

    @Transactional
    public List<Restaurant> findAllRestaurantsFilter(String cuisine){
        return find("select r from Restaurant r where r.cuisineType = :cuisine",
                Parameters.with("cuisine", cuisine))
                .list();
    }

}