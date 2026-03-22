package jdbc2.demo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Preparedstatement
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
			
			//String sql = "INSERT into student values(?,?,?)";
			//String sql = "DELETE from student where id = ?";
			String sql = "UPDATE student set age = ? where id = ?";
			
			// 3rd step creating statement
			PreparedStatement pstm = con.prepareStatement(sql);
			
			//To Insert
			/*pstm.setInt(1, 103);
			pstm.setString(2, "Pallavi");
			pstm.setInt(3, 22);
			pstm.setInt(1, 104);
			pstm.setString(2, "Keerthi");
			pstm.setInt(3, 19);*/
			
			//To Delete
			//pstm.setInt(1, 104);
			
			//To Update
			/*pstm.setInt(1, 20);
			pstm.setInt(2, 103);*/
			
			
			// 4th step execute query
			pstm.execute();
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
