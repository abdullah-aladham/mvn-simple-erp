package entities;

import java.util.*;

import jakarta.persistence.Entity;
@Entity
public class Order {
private int id;
private String Order_Name;
private Employee employee;
private Customer customer;
private LinkedList<Product> Products=new LinkedList<Product>();


}
