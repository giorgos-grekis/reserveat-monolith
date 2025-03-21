// This is an example

package gr.aueb.resreveat.persistence;
import gr.aueb.resreveat.domain.Table;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.RequestScoped;

import java.util.List;

@RequestScoped
public class ExampleRepository implements PanacheRepositoryBase<Table, Integer> {


    public void persistTable(Table table) {
        persist(table);
    }

        //    public List<Table> search(String table_number) {
//        if (table_number == null) {
//            return listAll();
//        }
//
//        return find("select tables from Tables tables where tables.table_number like :table_number" ,
//                Parameters.with("table_number", table_number + "%").map())
//                .list();
//    }


//    // persist to database
//    public void save(Table table) {
//        persist(table);
//    }
}
