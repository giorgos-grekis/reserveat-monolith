package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.Table;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TableRepository implements PanacheRepositoryBase<Table, Integer> {

}
