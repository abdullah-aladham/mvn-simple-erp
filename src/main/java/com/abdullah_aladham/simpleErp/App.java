package com.abdullah_aladham.simpleErp;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import io.github.cdimascio.dotenv.Dotenv;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws ClassNotFoundException
    {
    Dotenv dotenv=Dotenv.load();
       String url=dotenv.get("url");
       String user=dotenv.get("mysql_admin");
       String password= dotenv.get("mysql_password");
       try {
       Class.forName("com.mysql.cj.jdbc.Driver");
      Connection conn= DriverManager.getConnection(url,user,password);
      System.out.println(conn.getClientInfo());
       }
       catch(ClassNotFoundException e) {
       e.printStackTrace();
       }catch(SQLException sqlE) {
    	   sqlE.printStackTrace();
       }
       }
    }

