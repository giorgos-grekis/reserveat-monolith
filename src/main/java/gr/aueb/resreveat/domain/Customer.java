package gr.aueb.resreveat.domain;

import gr.aueb.resreveat.contacts.TelephoneNumber;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;

@Entity
public class Customer extends User {

    @Embedded
    private TelephoneNumber phoneNumber;

    public Customer() {}

    public Customer(String username, String password, String firstName, String lastName , String email) {
        super(username, password , firstName , lastName ,email );
    }

    public Customer(String username, String password, String firstName, String lastName , String email , String phoneNumber) {
        super(username, password , firstName , lastName ,email);
        this.phoneNumber = new TelephoneNumber(phoneNumber);
    }

    public TelephoneNumber getPhoneNumber() {
        return this.phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = new TelephoneNumber(phoneNumber);
    }

    public void setPhoneNumber(TelephoneNumber phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
