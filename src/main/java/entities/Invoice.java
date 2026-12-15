package entities;

import jakarta.persistence.Entity;

@Entity
public class Invoice {
private int Id;
private String Name;
private Order order;
private Employee employee;
private Customer Customer;

public Invoice(int id, String name, Order order, Employee employee, entities.Customer customer) {
	super();
	Id = id;
	Name = name;
	this.order = order;
	this.employee = employee;
	Customer = customer;
}
public int getId() {
	return Id;
}
public void setId(int id) {
	Id = id;
}
public String getName() {
	return Name;
}
public void setName(String name) {
	Name = name;
}
public Order getOrder() {
	return order;
}
public void setOrder(Order order) {
	this.order = order;
}
public Employee getEmployee() {
	return employee;
}
public void setEmployee(Employee employee) {
	this.employee = employee;
}
public Customer getCustomer() {
	return Customer;
}
public void setCustomer(Customer customer) {
	Customer = customer;
}

}
