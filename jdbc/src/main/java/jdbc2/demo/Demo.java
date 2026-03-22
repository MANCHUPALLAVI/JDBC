package jdbc2.demo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Statement;
public class Demo
{
	private static Connection con;
	private static String url = "jdbc:postgresql:"+"//localhost:5432/school?user=postgres&password=123";
	public static void main(String[] args)
	{
		try
		{
			Class.forName("org.postgresql.Driver");
			con = DriverManager.getConnection(url);
			System.out.println("Driver Loaded!!");
			//it will make autocommit as false or
			//it gives developer control to handle transaction
			con.setAutoCommit(false);
			//String sql = "INSERT into passenger values(101, 'pallavi', 21, 'BLR', 'BBSR')";
			//String sql = "INSERT into passenger values(102, 'pavani', 20, 'BLR', 'BBSR')";
			String sql = "INSERT into passenger values(103, 'keerthi',19, 'BLR', 'BBSR')";
			Statement stm = con.createStatement();
			stm.execute(sql);
			
			//String sql1 = "INSERT into flight values" + "(7433, 'AIR-INDIA', 'BLR', 'BBSR', '8:30amIST', '12:30pmIST')";
			//String sql1 = "INSERT into flight values" + "(7434, 'AIR-INDIA', 'BLR', 'BBSR', '8:30amIST', '12:30pmIST')";
			String sql1 = "INSERT into flight values" + "(7435, 'AIR-INDIA', 'BLR', 'BBSR', '8:30amIST', '12:30pmIST')";
			stm.execute(sql1);
			
			Savepoint savepoint = con.setSavepoint();
			
			//String sql2 = "INSERT into payment values(4113, 'pallavi',5321)";
			//String sql2 = "INSERT into payment values(4114, 'pavani',5321)";
			String sql2 = "INSERT into payment values(4115, 'keerthi',5321)";
			stm.execute(sql2);	
			
			if(Payment.isSuccess())
			{
				con.commit();	
			}
			else
			{
				if(con != null)
				{
					//con.rollback();
					con.rollback(savepoint);
					con.commit();
				}
				System.out.println("Payment Failed!!");
			}
		}catch (ClassNotFoundException e) {
		e.printStackTrace();
		}catch (SQLException e) {
			e.printStackTrace();
		}
		finally
		{
			try
			{
				con.close();
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}
	}
}