package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.Restaurant;
import gr.aueb.resreveat.domain.Table;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.NoResultException;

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
}
