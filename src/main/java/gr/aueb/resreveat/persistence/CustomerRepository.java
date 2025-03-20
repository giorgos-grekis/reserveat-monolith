package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.Customer;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.NoResultException;

@ApplicationScoped
public class CustomerRepository implements PanacheRepositoryBase<Customer, String> {

    public Customer findByUsername(String username) {
        PanacheQuery<Customer> query = find("username", username);

        try {
            return query.singleResult();
        } catch(NoResultException ex) {
            return null;
        }

    }
}