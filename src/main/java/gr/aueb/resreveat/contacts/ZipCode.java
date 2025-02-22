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

    public boolean isValid() {
        return true;
    }

    @Override
    public boolean equals(Object other) {
        if (other == null) {
            return false;
        }

        if (this == other) {
            return true;
        }

        if (!(other instanceof ZipCode theZipCode)) {
            return false;
        }

        return zipcode == null
                ? theZipCode.zipcode == null
                : zipcode.equals(theZipCode.zipcode);
    }

    @Override
    public String toString() {
        return zipcode;
    }
}
