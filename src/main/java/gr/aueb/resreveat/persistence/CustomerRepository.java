package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.Customer;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CustomerRepository implements PanacheRepositoryBase<Customer, String> {

    public Customer findByUsername(String username) {
        return find("username", username).firstResult();
    }
}