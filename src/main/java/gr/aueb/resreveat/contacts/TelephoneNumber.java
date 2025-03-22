package gr.aueb.resreveat.contacts;


import gr.aueb.resreveat.util.TelephoneNumberValidator;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class TelephoneNumber {

    @Column(name = "phone_number", nullable = true)
    private String phonenumber;

    public TelephoneNumber(){}

    public TelephoneNumber(String phonenumber) {
        setTelephoneNumber(phonenumber);
    }

    public TelephoneNumber(String phonenumber, String countryCode){
        setTelephoneNumberCountryCode(phonenumber, countryCode);
    }

    public String getTelephoneNumber() {
        return phonenumber;
    }

    public void setTelephoneNumber(String phonenumber) {
//        if (!TelephoneNumberValidator.isValidPhoneNumber(phonenumber)){
//            throw new IllegalArgumentException("Invalid phone number");
//        }
        this.phonenumber = phonenumber;
    }

    public void setTelephoneNumberCountryCode(String phonenumber, String countryCode) {
//        if (!TelephoneNumberValidator.isValidPhoneNumber(phonenumber, countryCode.toUpperCase())){
//            throw new IllegalArgumentException("Invalid phone number");
//        }
        this.phonenumber = phonenumber;
    }

}
