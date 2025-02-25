package gr.aueb.resreveat.contacts;


import gr.aueb.resreveat.util.EmailValidator;
import jakarta.persistence.Embeddable;

@Embeddable
public class EmailAddress {

    private String eMail;

    public EmailAddress() {}

    public EmailAddress(String email) {
        if (!setEmailAddress(email)){
            throw new IllegalArgumentException("Invalid email address");
        }
    }

    public String getEmailAddress() {
        return eMail;
    }

    public boolean setEmailAddress(String email) {
        if(!EmailValidator.isValidEmail(email)) {return false;}
        this.eMail = email;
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

        if (!(other instanceof EmailAddress theEmail)) {
            return false;
        }

        return eMail == null ? theEmail.getEmailAddress() == null
                : eMail.equals(theEmail.getEmailAddress());
    }

    @Override
    public int hashCode() {
        return eMail == null ? 0 : eMail.hashCode();
    }

    @Override
    public String toString() {
        return eMail;
    }
}
