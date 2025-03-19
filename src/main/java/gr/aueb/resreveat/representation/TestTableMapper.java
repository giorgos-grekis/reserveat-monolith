package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.Table;
import gr.aueb.resreveat.resouce.RestaurantUri;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;

import java.util.List;

//  CDI need injectionStrategy info
// uses = {PublisherMapper.class, AuthorMapper.class, IsbnMapper.class} => dilwneis tous mappers poy tha xreiastei gia na kanei to mapping
@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR, uses = {})
public abstract class TestTableMapper {

    public abstract TableRepresentation toRepresentation(Table table);

    public abstract List<TableRepresentation> toRepresentationList(List<Table> table);
}
