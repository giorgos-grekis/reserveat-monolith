package gr.aueb.resreveat.contacts;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Embeddable
public class ZipCode{

    private String zipcode;

    public ZipCode(){}

    public ZipCode(String zipcode) {
        this.zipcode = zipcode;
    }

    public String getCode() {
        return zipcode;
    }

}
