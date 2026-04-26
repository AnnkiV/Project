package Hospital.Management.System;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;

public class conn {
	
	Connection connection;
	Statement statement;
	
	
	public conn() {
		try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_management_system","root","Ankita#2004");
			statement = connection.createStatement();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
