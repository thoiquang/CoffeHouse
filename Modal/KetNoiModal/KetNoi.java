package KetNoiModal;

import java.sql.Connection;
import java.sql.DriverManager;

public class KetNoi {
	public static Connection cn;
	public void ketNoi() {
		try {
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			System.out.println("da nap");
			String st = "jdbc:sqlserver://DESKTOP-3A5EOBM\\SQLTUAN:1433;databaseName=ShuShi;user=sa; password=123123";
			cn = DriverManager.getConnection(st);
			System.out.println("da ket noi toi QLsach");
		} catch (Exception e) {
			
			e.printStackTrace();
			System.out.println(e.getMessage());
			// TODO: handle exception
		}
	}
}
