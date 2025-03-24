package gr.aueb.reserveat.representation;

import gr.aueb.reserveat.Fixture;
import gr.aueb.resreveat.domain.Table;

import gr.aueb.resreveat.representation.TableMapper;
import gr.aueb.resreveat.representation.TableRepresentation;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
public class TableMapperTest {

    @Inject
    TableMapper tableMapper;

    @Test
    void testToModel() {
        TableRepresentation representation = Fixture.getTableRepresentation();

        Table entity = tableMapper.toModel(representation);

        assertNotNull(entity, "to entity den einai null");
//        assertEquals(representation.id, entity.getId(), "to getId() den einai equal");
        assertEquals(representation.tableNumber, entity.getTableNumber(), "to getTableNumber() den einai equal");
        assertEquals(representation.capacity, entity.getCapacity(), "to getCapacity() den einai equal");

        // Restaurant είναι ignored στο mapping, άρα πρέπει να είναι null
        assertNull(entity.getRestaurant());
    }

//    @Test
//    void testToRepresentationList() {
//        List<Table> tables = Fixture.getTableList();
//        List<TableRepresentation> representations = tableMapper.toRepresentationList(tables);
//
//        assertNotNull(representations);
//        assertEquals(tables.size(), representations.size());
//
//        for (int i = 0; i < tables.size(); i++) {
//            Table table = tables.get(i);
//            TableRepresentation representation = representations.get(i);
//
//            assertEquals(table.getId(), representation.id);
//            assertEquals(table.getTableNumber(), representation.tableNumber);
//            assertEquals(table.getCapacity(), representation.capacity);
//        }
//    }
}
