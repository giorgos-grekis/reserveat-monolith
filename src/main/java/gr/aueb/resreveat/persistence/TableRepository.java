package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.Restaurant;
import gr.aueb.resreveat.domain.Table;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class TableRepository implements PanacheRepositoryBase<Table, Integer> {
    public Table findById(Integer id) {
        PanacheQuery<Table> query = find("id", id);

        try {
            return query.singleResult();
        } catch(NoResultException ex) {
            return null;
        }
    }

    @Transactional
    public List<Table> findByRestaurant(Integer restaurantId) {
        return find("select t from Table t where t.restaurant.id = :id",
                Parameters.with("id", restaurantId))
                .list();
    }
}
