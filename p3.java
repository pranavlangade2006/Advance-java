import java.sql.*;
class demo{
	public static void main(String[]args){
	try{
	Class.forName("com.mysql.cj.jdbc.Driver");
	System.out.println("driver loaded");
	String url = "jdbc:mysql: || localhost:3306| ";
	String userName = "root";
	String pass = "*********";
	Connection con = DriverManager.getConnection(url,userName,pass);
	System.out.println("mysql connected");
	}catch (ClassNotFoundException | SQLException e){
	System.out.println("e.getMessage()");
	}
}
	}
