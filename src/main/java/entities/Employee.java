package entities;

import EntityEnums.EmployeeRoleEnum;

public class Employee extends User{
	
public Employee(int id, String name) {
		super(id, name);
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
