package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.contacts.EmailAddress;
import gr.aueb.resreveat.domain.User;
import jakarta.persistence.DiscriminatorValue;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class UserMapper {

    public static final UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    // Χαρτογράφηση για το User και UserRepresentation
    @Mapping(target = "userType", source = "user", qualifiedByName = "mapUserType")
    public abstract UserRepresentation toRepresentation(User user);

    // Χαρτογράφηση για λίστα χρηστών
    public abstract List<UserRepresentation> toRepresentationList(List<User> users);

    // Χαρτογράφηση του email
    public String mapEmail(EmailAddress email) {
        return email != null ? email.toString() : null;
    }

    // Μέθοδος που επιστρέφει το userType
    @org.mapstruct.Named("mapUserType")
    public String mapUserType(User user) {
        // Παίρνουμε την τιμή του userType από το DiscriminatorColumn
        return user.getClass().getAnnotation(DiscriminatorValue.class).value();
    }
}

