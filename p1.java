class demo{
	public static void main(String[]args){
		Class.forName("com.mysql.cj.jdbc.drive");
		System.out.println("driver loaded");
	}
}

//: error: unreported exception ClassNotFoundException; must be caught or declared to be thrown
                Class.forName("com.mysql.cj.jdbc.drive");