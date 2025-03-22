package gr.aueb.resreveat.domain;

import gr.aueb.resreveat.contacts.EmailAddress;

import gr.aueb.resreveat.util.PasswordEncryptionUtil;
import jakarta.json.bind.annotation.JsonbProperty;
import jakarta.persistence.*;

@Entity
@jakarta.persistence.Table(name = "users")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "user_type", discriminatorType = DiscriminatorType.STRING)
public abstract class User {

 @Id
 @Column(name = "username", nullable = false)
 private String username;

 @Column(name = "password", nullable = false)
 private String password;

 @Column(name = "first_name", nullable = false)
 private String firstName;

 @Column(name = "last_name", nullable = false)
 private String lastName;

 @Embedded
 @Column(name = "email" , nullable = false)
 private EmailAddress email;

 public User(){}

public User(String username, String password , String firstName, String lastName, String email) {
 this.firstName = firstName;
 this.lastName = lastName;
 setPassword(password);
 setUsername(username);
 this.email = new EmailAddress(email);
}

 public String getUsername() {
  return username;
 }

 public String getPassword() {return password; }

 @JsonbProperty("userType") // Ονομάζουμε το πεδίο στο JSON
 public String getUserType() {
  return this.getClass().getAnnotation(DiscriminatorValue.class).value();
 }

 public void setUsername(String username) {
  if (username != null && !username.isEmpty()) {
   this.username = username;
  } else {
   throw new IllegalArgumentException("Username cannot be null");
  }
 }

 public void setPassword(String password) {
  if (password != null && password.length() >= 8) {
   this.password = PasswordEncryptionUtil.encryptPassword(password);
  } else {
   throw new IllegalArgumentException("Password must be at least 8 characters and not null");
  }
 }

 public boolean matchesPassword(String password) {
  return PasswordEncryptionUtil.checkPassword(password, this.password);
 }

 public void setFirstName(String firstName) {
  this.firstName = firstName;
 }

  public String getFirstName() {
   return firstName;
  }
  public void setLastName(String lastName) {
  this.lastName = lastName;
  }

  public String getLastName() {
   return lastName;
  }

  public EmailAddress getEmail() {
  return email;
  }



}
