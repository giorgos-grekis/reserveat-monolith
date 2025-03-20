package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.Table;
import gr.aueb.resreveat.resouce.RestaurantUri;
import org.mapstruct.AfterMapping;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

//  CDI need injectionStrategy info
// uses = {PublisherMapper.class, AuthorMapper.class, IsbnMapper.class} => dilwneis tous mappers poy tha xreiastei gia na kanei to mapping
@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR, uses = {})
public abstract class TestTableMapper {

    public abstract TestTableRepresentation toRepresentation(Table table);

    public abstract List<TestTableRepresentation> toRepresentationList(List<Table> table);


    @AfterMapping
    protected void connectToCategory(TestTableRepresentation representation,
                                     @MappingTarget Table table) {

//        if (representation.id != null && representation.capacity != null) {
//            BorrowerCategory category = borrowerCategoryRepository.findById(representation.category.id);
//            if (category == null) {
//                throw new RuntimeException();
//            }
//            table.setCategory(category);
//        }
    }
}
