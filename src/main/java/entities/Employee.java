package entities;

import EntityEnums.EmployeeRoleEnum;
import jakarta.persistence.Entity;
@Entity
public class Employee extends User{
	
public Employee(int id, String name,String MobileNum ,String username, String email) {
		super(id, name, MobileNum, username, email);
		// TODO Auto-generated constructor stub
	}
private EmployeeRoleEnum role;


public EmployeeRoleEnum getRole() {
	return role;
}

public void setRole(EmployeeRoleEnum role) {
	this.role = role;
}




}
