package gr.aueb.resreveat.domain;


import gr.aueb.resreveat.contacts.EmailAddress;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ADMIN")
public  abstract class Admin extends User {

    public Admin() {
    }

    public Admin(String username, String password, String firstName, String lastName, String email) {
        super(username, password, firstName, lastName, email);

    }
}
