package gr.aueb.resreveat.domain;

import jakarta.persistence.Entity;

@Entity
public class Customer extends User {

    private String phoneNumber;
    private String address;

    public Customer() {}

    public Customer(String username, String password, String firstName, String lastName , String email) {
        super(username, password , firstName , lastName ,email );
    }

    public Customer(String username, String password, String firstName, String lastName , String email , String phoneNumber, String address) {
        super(username, password , firstName , lastName ,email);
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber() {
         return phoneNumber;
    }


    public void setAddress(String address) {
         this.address = address;
    }

    public String getAddress() {
        return address;
    }
}
