package gr.aueb.resreveat.contacts;


import gr.aueb.resreveat.util.EmailValidator;

public class EmailAddress {

    private String email;

    public EmailAddress(String email) {
        this.email = email;
    }

    public String getAddress() {
        return email;
    }

    public boolean setAddress(String email) {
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
        return email == null ? theEmail.getAddress() == null
                : email.equals(theEmail.getAddress());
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
