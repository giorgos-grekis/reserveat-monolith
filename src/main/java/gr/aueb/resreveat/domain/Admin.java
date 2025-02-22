package gr.aueb.resreveat.domain;


import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
@DiscriminatorValue("ADMIN")
public  abstract class Admin extends User {

    public Admin() {}


    public Admin(String username, String password, String firstName, String lastName , String email) {
        super(username, password , firstName , lastName ,email );
    }

}
