package jdbc2.demo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Statement1
{
	private static String url = "jdbc:postgresql://localhost:5432/school";
	private static String user = "postgres";
	private static String password="123";

	public static void main(String[] args)
	{
		try {
			// 1st step Load and register driver software
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver Loaded!!!");
			
			// 2nd step establish connection to DB
			Connection con = DriverManager.getConnection(url, user, password);
			System.out.println("Connection Established for school DB");
			
			// 3rd step creating statement
			Statement stm = con.createStatement();
			//String sql = "INSERT into student values(101, 'Deepu', 21)";
			//String sql = "INSERT into student values(102, 'Girish', 22)";
			//String sql = "INSERT into student values(103, 'Keerthi', 20)";
			//String sql = "DELETE from student where id = 103";
			String sql = "UPDATE student set age = 19 where id = 102";
			
			
			// 4th step execute query
			stm.execute(sql);
			System.out.println("Data Saved!!!");
			
			// 5th step closing connection
			con.close();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
