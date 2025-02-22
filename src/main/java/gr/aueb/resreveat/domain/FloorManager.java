package gr.aueb.resreveat.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;


@Entity
@DiscriminatorValue("FLOORMANAGER")
public class FloorManager extends Admin{

    // private Integer age;

    public FloorManager() {}

    public FloorManager(String username, String password, String firstName, String lastName , String email) {
        super(username, password , firstName , lastName ,email );
    }

//    public FloorManager(String username, String password, String firstName, String lastName , String email, Integer age) {
//        super(username, password , firstName , lastName ,email )
//    }


}
