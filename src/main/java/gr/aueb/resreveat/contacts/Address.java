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

}
