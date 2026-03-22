package jdbc2.demo;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class Test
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
			DatabaseMetaData data = con.getMetaData();
			System.out.println(data.getDriverName());
			System.out.println(data.getDriverVersion());
			System.out.println(data.getDatabaseProductName());
			System.out.println(data.getDatabaseProductVersion());
			
			String sql = "SELECT * from student where age >= ?";
			
			// 3rd step creating statement
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setInt(1, 21);
			
			// 4th step execute query
			ResultSet rs = pstm.executeQuery();
			while(rs.next())
			{
				System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
			}
			ResultSetMetaData metaData = rs.getMetaData();
			System.out.println(metaData.getColumnName(1));
			System.out.println(metaData.getColumnTypeName(1));
			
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
