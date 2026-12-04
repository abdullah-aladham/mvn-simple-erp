package entities;
import java.util.*;
public class Customer extends User {
public Customer(int id, String name) {
		super(id, name);
		// TODO Auto-generated constructor stub
	}
//private int id;
//private String Name;
private LinkedList<Order>Customer_Orders=new LinkedList<Order> ();
private LinkedList<Invoice> Customer_Invoices =new LinkedList<Invoice>();
}
