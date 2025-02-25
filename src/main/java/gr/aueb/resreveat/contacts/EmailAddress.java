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

    @Override
    public boolean equals(Object other) {
        if (other == null) {
            return false;
        }

        if (this == other) {
            return true;
        }

        if (!(other instanceof EmailAddress)) {
            return false;
        }

        EmailAddress theEmail = (EmailAddress) other;
        return email == null ? theEmail.getEmailAddress() == null
                : email.equals(theEmail.getEmailAddress());
    }

    @Override
    public int hashCode() {
        return email == null ? 0 : email.hashCode();
    }

    @Override
    public String toString() {
        return email;
    }
}
