package DangNhapModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import KetNoiModal.KetNoi;

public class DangNhapDAO {
	public DangNhap checkdn(String un, String pass) throws Exception {
	    KetNoi kn = new KetNoi();
	    kn.ketNoi();
	    String sql = "select * from DangNhap where TenDangNhap = ? and MatKhau = ?";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);
	    cmd.setString(1, un);
	    cmd.setString(2, pass); // Đảm bảo pass đã được mã hóa MD5 trước khi gọi hàm này
	    ResultSet rs = cmd.executeQuery();
	    if (rs.next() == false) {
	        return null;
	    } else {
	        String tendangnhap = rs.getString("TenDangNhap");
	        String matkhau = rs.getString("MatKhau");
	        Boolean quyen = rs.getBoolean("Quyen");

	        DangNhap dn = new DangNhap(tendangnhap, matkhau, quyen);
	        rs.close();
	        kn.cn.close();
	        return dn;
	    }
	}
	public ArrayList<DangNhap> getdangnhap()throws Exception{
		ArrayList<DangNhap> ds = new ArrayList<DangNhap>();
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "select * from DangNhap";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();  
		while (rs.next()) {
			String  tendangnhap = rs.getString("TenDangNhap");
			String matkhau = rs.getString("MatKhau");
			Boolean quyen = rs.getBoolean("Quyen");
			ds.add(new DangNhap(tendangnhap, matkhau, quyen));
		}
		rs.close();
		kn.cn.close();
		return ds;
	}
	public int insertdangnhap(String un,String pass,Boolean q) throws Exception {
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "insert into DangNhap (TenDangNhap,MatKhau,Quyen) values(?,?,?)";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		// gan
		cmd.setString(1,un);
		cmd.setString(2,pass);
		cmd.setBoolean(3,q);
		// Thực thi
		int add = cmd.executeUpdate();
		kn.cn.close();
		return add;
	}
	public int deletedangnhap(String un) throws Exception {
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "delete from DangNhap where TenDangNhap = ?";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		// gan
		cmd.setString(1,un);
		// Thực thi
		int check2 = cmd.executeUpdate();
		kn.cn.close();
		return check2;
	}
	public int updatedangnhap(String un,String pass,Boolean q) throws Exception {
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "update DangNhap set MatKhau=?,Quyen=? where TenDangNhap=?";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		// gan
		cmd.setString(1,pass);
		cmd.setBoolean(2,q);
		cmd.setString(3,un);
		// Thực thi
		int check = cmd.executeUpdate();
		kn.cn.close();
		return check;
	}
	public int kttrung(String un) throws Exception {
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "select * from DangNhap where TenDangNhap=?";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		// gan
		cmd.setString(1, un);
		// Thực thi
		ResultSet rs = cmd.executeQuery();
		if (rs.next() == false)
			return 1;
		else return 0;
	}
}
