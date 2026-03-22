package jdbc2.demo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class BatchExecution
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
			
			//For Insertion
			/*pstm.setInt(1, 104);
			pstm.setString(2, "Pavani");
			pstm.setInt(3, 22);
			pstm.addBatch();
			
			pstm.setInt(1, 105);
			pstm.setString(2, "Lakshmi");
			pstm.setInt(3, 18);
			pstm.addBatch();
			
			pstm.setInt(1, 106);
			pstm.setString(2, "Lasya");
			pstm.setInt(3, 18);
			pstm.addBatch();*/
			
			/*pstm.setInt(1, 107);
			pstm.setString(2, "Hindu");
			pstm.setInt(3, 15);
			pstm.addBatch();
			
			pstm.setInt(1, 108);
			pstm.setString(2, "Keerthi");
			pstm.setInt(3, 20);
			pstm.addBatch();
			
			pstm.setInt(1, 109);
			pstm.setString(2, "Praveen");
			pstm.setInt(3, 11);
			pstm.addBatch();*/
			
			
			//For Delete
			/*pstm.setInt(1, 107);
			pstm.addBatch();
			pstm.setInt(1, 108);
			pstm.addBatch();
			pstm.setInt(1, 109);
			pstm.addBatch();*/
			
			
			//for update
			pstm.setInt(1, 21);
			pstm.setInt(2, 104);
			pstm.addBatch();
			pstm.setInt(1, 19);
			pstm.setInt(2, 105);
			pstm.addBatch();
			pstm.setInt(1, 13);
			pstm.setInt(2, 106);
			pstm.addBatch();
			
			// 4th step execute query
			pstm.executeBatch();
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
