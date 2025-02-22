package gr.aueb.resreveat.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("OWNER")
public class Owner extends Admin{

    public Owner() {}

    public Owner(String username, String password, String firstName, String lastName , String email) {
        super(username, password , firstName , lastName ,email );
    }


}



