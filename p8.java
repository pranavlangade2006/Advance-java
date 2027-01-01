class student{
	int id;
	string name;
	int marks;
	student(int id, string name, int age){
	this.id = id;
	this.name = name;
	this.age = age;
}
	int get id(){
	return id;
	}
	
	string get name(){
	return name;
	}
	
	int get age(){
	return age;
	}
}

class studentdao{
	public void add student(student){
Class.forName("com.mysql.cj.jdbc.Driver");
	System.out.println("driver loaded");
	String url = "jdbc:mysql://localhost:3306/college";
	String name = "root";
	String pass = "********";
	Connection con = DriverManager.getConnection(url,name,pass);
	System.out.println(""connection done)
	
}
	}


class demo{
	
	public static void main(String[]args){
		student s1 = new student(1,"pranav",89);
		student s2 = new student(2,"rohan",56);
		student s3 = new student(3,"yash",89);
	}

try{
	Class.forName("com.mysql.cj.jdbc.Driver");
	System.out.println("driver loaded");
	String url = "jdbc:mysql://localhost:3306/college";
	String name = "root";
	String pass = "********";
	Connection con = DriverManager.getConnection(url,name,pass);
	System.out.println("")