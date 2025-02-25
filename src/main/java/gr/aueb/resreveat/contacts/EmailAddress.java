package gr.aueb.resreveat.contacts;


import gr.aueb.resreveat.util.EmailValidator;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class EmailAddress {

    @Column(name = "email", unique = true, nullable = false)
    private String email;

    public EmailAddress() {}

    public EmailAddress(String email) {
        if (!setEmailAddress(email)){
            throw new IllegalArgumentException("Invalid email address");
        }
    }

    public String getEmailAddress() {
        return email;
    }

    public boolean setEmailAddress(String email) {
        if(!EmailValidator.isValidEmail(email)) {return false;}
        this.email = email;
        return true;
    }

}
