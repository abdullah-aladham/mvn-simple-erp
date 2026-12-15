package entities;

import jakarta.persistence.Entity;

@Entity
public class Product {
private int id;
private String Name;
private double quantity;

public Product(int id, String name, double quantity) {
	super();
	this.id = id;
	Name = name;
	this.quantity = quantity;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return Name;
}
public void setName(String name) {
	Name = name;
}
public double getQuantity() {
	return quantity;
}
public void setQuantity(double quantity) {
	this.quantity = quantity;
}

}
