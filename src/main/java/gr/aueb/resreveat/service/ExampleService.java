package gr.aueb.resreveat.service;

import gr.aueb.resreveat.domain.Table;
import gr.aueb.resreveat.persistence.ExampleRepository;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;

@RequestScoped
public class ExampleService {
    @Inject
    ExampleRepository exampleRepository;

    public Table createTable(Table table) {
        if (table.getId() == null) {
            throw new RuntimeException("Table ID is required.");
        }
        exampleRepository.persistTable(table);
        return table;
    }

}
