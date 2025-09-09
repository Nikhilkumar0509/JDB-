package Factory;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

public class update_example {
	public static void main(String[] args) throws Exception{
		Connection con = DBconn.getConn();
		Statement stmt = con.createStatement();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter empid to update");
		String empid = sc.nextLine();
		
		System.out.println("Enter empname");
		String empname = sc.nextLine();
		
		int rowsAffected = stmt.executeUpdate("UPDATE emp1 SET name = '"+empname+"' WHERE id='"+ empid+"'");
		
		if(rowsAffected>0) {
			System.out.println("Records Updated Successfully");
		}else {
			System.out.print("Employee Id not found. Update Failed");
			stmt.close();
			con.close();
			sc.close();
		}
	}
}
