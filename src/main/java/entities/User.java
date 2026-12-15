package entities;
 import jakarta.persistence.Entity;
 @Entity
public class User {

private int id;
private String name;
private String MobileNumber;
private String Username;
private String Email;

public User(int id, String name,String MobileNum ,String username, String email) {
	super();
	this.id = id;
	this.name = name;
	this.MobileNumber=MobileNum;
	this.Username=username;
	this.Email=email;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getMobileNumber() {
	return MobileNumber;
}
public void setMobileNumber(String mobileNumber) {
	MobileNumber = mobileNumber;
}
public String getUsername() {
	return Username;
}
public void setUsername(String username) {
	Username = username;
}
public String getEmail() {
	return Email;
}
public void setEmail(String email) {
	Email = email;
}


}
