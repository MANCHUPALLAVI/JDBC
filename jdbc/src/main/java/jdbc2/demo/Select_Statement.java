package jdbc2.demo;//SELECT(Statement)
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Select_Statement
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
			
			String sql = "SELECT * from student";
			
			// 3rd step creating statement
			Statement stm = con.createStatement();
			// 4th step execute query
			ResultSet rs = stm.executeQuery(sql);
			while(rs.next())
			{
				System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
			}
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
