package gr.aueb.resreveat.contacts;

import jakarta.persistence.*;


@Embeddable
public class Address {
    @Column(name="street", length=50)
    private String street;

    @Column(name="number", length = 10)
    private String number;

    @Column(name="city", length = 50)
    private String city;

    @Embedded
    private ZipCode zipcode;

    @Column(name="country", length=50)
    private String country = "Ελλάδα";

    public Address() {}

    public Address(String street, String number, String city, String zipcode, String country) {
        this.zipcode = new ZipCode(zipcode);
        this.street = street;
        this.number = number;
        this.city = city;
        this.country = country;
    }

    public Address(String street, String number, String city, ZipCode zipcode, String country) {
        this.zipcode = zipcode;
        this.street = street;
        this.number = number;
        this.city = city;
        this.country = country;
    }

    public Address(Address address) {
        this.street = address.getStreet();
        this.number = address.getNumber();
        this.city = address.getCity();
        this.zipcode = address.getZipCode();
        this.country = address.getCountry();
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getStreet() {
        return street;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getNumber() {
        return number;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }

    public void setZipCode(String zipcode) {
        this.zipcode = new ZipCode(zipcode);
    }

    public ZipCode getZipCode() {
        return zipcode;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCountry() {
        return country;
    }

    @Override
    public boolean equals(Object other) {
        if (other == null) {
            return false;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof Address)) {
            return false;
        }

        Address theAddress = (Address) other;
        if (!(street == null ? theAddress.street
                == null : street.equals(theAddress.street))) {
            return false;
        }
        if (!(number == null ? theAddress.number
                == null : number.equals(theAddress.number))) {
            return false;
        }
        if (!(city == null ? theAddress.city
                == null : city.equals(theAddress.city))) {
            return false;
        }
        if (!(zipcode == null ? theAddress.zipcode
                == null : zipcode.equals(theAddress.zipcode))) {
            return false;
        }
        if (!(country == null ? theAddress.country
                == null : country.equals(theAddress.country))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString(){
        return String.format("Address: %s %s %s %s %s", street, number, city, country, zipcode);
    }
}
