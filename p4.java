import java.sql.*;
class demo{
	public static void main(String[]args){
	try{
	Class.forName("com.mysql.cj.jdbc.Driver");
	System.out.println("driver loaded");
	String url = "jdbc:mysql://localhost:3306/college";
	String userName = "root";
	String pass = "***********";
	Connection con = DriverManager.getConnection(url,userName,pass);
	System.out.println("mysql connected");
	Statement Stm = con.createStatement();
	String q = "insert into student vaalues(7,'A',27,'satara')";
	Stm.executeUpdate(q);
	System.out.println("data inserted");
	}catch (ClassNotFoundException | SQLException e){
	System.out.println(e.getMessage());
	}
}
	}