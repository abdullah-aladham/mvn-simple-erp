package entities;
import java.util.*;

import jakarta.persistence.Entity;
@Entity
public class Customer extends User {
public Customer(int id, String name,String MobileNum ,String username, String email) {
		super(id, name,MobileNum,username,email);
		// TODO Auto-generated constructor stub
	}
//private int id;
//private String Name;
private LinkedList<Order>Customer_Orders=new LinkedList<Order> ();
private LinkedList<Invoice> Customer_Invoices =new LinkedList<Invoice>();

public LinkedList<Order> getCustomer_Orders() {
	return Customer_Orders;
}
public void setCustomer_Orders(LinkedList<Order> customer_Orders) {
	Customer_Orders = customer_Orders;
}
public LinkedList<Invoice> getCustomer_Invoices() {
	return Customer_Invoices;
}
public void setCustomer_Invoices(LinkedList<Invoice> customer_Invoices) {
	Customer_Invoices = customer_Invoices;
}

}
