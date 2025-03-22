package gr.aueb.resreveat.dto;

import gr.aueb.resreveat.contacts.TelephoneNumber;

public class CustomerUserRequest {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String email;
    private String userType;  // ENUM('owner', 'floor_manager')
//    private TelephoneNumber phoneNumber;

    private String phoneNumber;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }

//    public void setPhoneNumber(String phoneNumber) {
//        //        this.phoneNumber = phoneNumber;
//        this.phoneNumber = new TelephoneNumber(phoneNumber);
//    }

//    public String getPhoneNumber() { return phoneNumber.getTelephoneNumber(); }
//
//    public void setPhoneNumber(String phoneNumber) {
//        //        this.phoneNumber = phoneNumber;
//        this.phoneNumber = new TelephoneNumber(phoneNumber);
//    }

    public String getUserType() { return userType; }
    public void setUserType(String userType) { this.userType = userType; }

}
