package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.Review;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.RequestScoped;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;

import java.util.List;


@RequestScoped
public class ReviewRepository implements PanacheRepositoryBase<Review,Integer> {



    public Review findById(Integer id) {
        PanacheQuery<Review> query = find("select r from Review r where r.id=:id",
                Parameters.with("id", id));
        try {
            return query.singleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public List<Review> findByRestaurantId(Integer restaurantId) {
        PanacheQuery<Review> query = find("select r from Review r where r.restaurant.id=:restaurantId",
                Parameters.with("restaurantId",restaurantId));
        try {
            return query.list();
        } catch (NoResultException e) {
            return null;
        }
    }

    public void create(Review review) {
            persist(review);
    }

//    public static void save(Review review) {
//    }



}
