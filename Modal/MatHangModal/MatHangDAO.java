package MatHangModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import KetNoiModal.KetNoi;


public class MatHangDAO {
	
	public ArrayList<MatHang> getmathang() throws Exception{
		ArrayList<MatHang> ds = new ArrayList<MatHang>();
		try {
			KetNoi kn = new KetNoi();
			kn.ketNoi();
			String sql = "SELECT * FROM MatHang ";
			PreparedStatement cmd = kn.cn.prepareStatement(sql);
	  
	        
	        ResultSet rs = cmd.executeQuery();
	    	while(rs.next()) {
		    	
		    	Long idhang = rs.getLong("IDhang");
		    	Long idloai = rs.getLong("IDloai");
		    	String tenhang = rs.getString("tenhang");
		    	String mota = rs.getString("mota");
		    	Long gia = rs.getLong("gia");
		    	Long soluong = rs.getLong("soluong");
		    	String anh = rs.getString("anh");
		    	
		    	ds.add( new MatHang(idhang, idloai, tenhang, mota, gia, anh, soluong));
		    }
	    	rs.close();
			kn.cn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ds;
	}
	public ArrayList<ThongKe> thongke()throws Exception{
		ArrayList<ThongKe> ds = new ArrayList<ThongKe>();
		try {
			KetNoi kn = new KetNoi();
			kn.ketNoi();
			String sql = "SELECT dbo.MatHang.tenhang, dbo.MatHang.anh, COUNT(dbo.ChiTietHoaDon.soluongmua) AS DaBan\r\n"
					+ "FROM     dbo.ChiTietHoaDon INNER JOIN\r\n"
					+ "                  dbo.MatHang ON dbo.ChiTietHoaDon.IDhang = dbo.MatHang.IDhang INNER JOIN	\r\n"
					+ "                  dbo.HoaDon ON dbo.ChiTietHoaDon.IDhoadon = dbo.HoaDon.IDhoadon				\r\n"
					+ "WHERE  (dbo.HoaDon.damua = 1)					\r\n"
					+ "GROUP BY dbo.MatHang.tenhang, dbo.MatHang.anh";
			PreparedStatement cmd = kn.cn.prepareStatement(sql);
			ResultSet rs = cmd.executeQuery();
			while(rs.next()) {
		    	
	    		
		    	String tenhang = rs.getString("tenhang");
		    	
		    	
		    	String anh = rs.getString("anh");
		    	Long soluong = rs.getLong("DaBan");
		    	ds.add( new ThongKe(tenhang, anh, soluong));
		    }
	    	rs.close();
			kn.cn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ds;
	}
	public ArrayList<MatHang> timhang(String key) throws Exception{
		ArrayList<MatHang> ds = new ArrayList<MatHang>();
		try {
			KetNoi kn = new KetNoi();
			kn.ketNoi();
			String sql = "select * from MatHang where tenhang like N'%"+key+"%' ";
			PreparedStatement cmd = kn.cn.prepareStatement(sql);
	 
	        
	        ResultSet rs = cmd.executeQuery();
	    	while(rs.next()) {
		    	
	    		Long idhang = rs.getLong("IDhang");
		    	Long idloai = rs.getLong("IDloai");
		    	String tenhang = rs.getString("tenhang");
		    	String mota = rs.getString("mota");
		    	Long gia = rs.getLong("gia");
		    	Long soluong = rs.getLong("soluong");
		    	String anh = rs.getString("anh");
		    	
		    	ds.add( new MatHang(idhang, idloai, tenhang, mota, gia, anh, soluong));
		    }
	    	rs.close();
			kn.cn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ds;
	}
	public ArrayList<MatHang> timhangbyloai(String key) throws Exception{
		ArrayList<MatHang> ds = new ArrayList<MatHang>();
		try {
			KetNoi kn = new KetNoi();
			kn.ketNoi();
			String sql = "select * from MatHang m\r\n"
					+ "left join LoaiHang l on m.IDloai = l.IDloai\r\n"
					+ "where m.IDloai like N'%"+key+"%' ";
			PreparedStatement cmd = kn.cn.prepareStatement(sql);
	 
	        
	        ResultSet rs = cmd.executeQuery();
	    	while(rs.next()) {
		    	
	    		Long idhang = rs.getLong("IDhang");
		    	Long idloai = rs.getLong("IDloai");
		    	String tenhang = rs.getString("tenhang");
		    	String mota = rs.getString("mota");
		    	Long gia = rs.getLong("gia");
		    	Long soluong = rs.getLong("soluong");
		    	String anh = rs.getString("anh");
		    	
		    	ds.add( new MatHang(idhang, idloai, tenhang, mota, gia, anh, soluong));
		    }
	    	rs.close();
			kn.cn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ds;
	}
	public int counthang()throws Exception{
		try {
	        KetNoi kn = new KetNoi();
	        kn.ketNoi();
	        String sql = "SELECT COUNT(*) AS total FROM MatHang";
	        PreparedStatement cmd = kn.cn.prepareStatement(sql);
	        ResultSet rs = cmd.executeQuery();
	        if(rs.next()) {
	            return rs.getInt("total");
	        }
	        rs.close();
	        kn.cn.close();
	    } catch (Exception e) {
	        
	    }
	    return 0;
	}
	public int countSachByMaLoai(String maLoai) throws Exception {
	    int count = 0;
	    try {
	        KetNoi kn = new KetNoi();
	        kn.ketNoi();
	        String sql = "SELECT COUNT(*) AS total FROM MatHang WHERE IDloai = N'"+maLoai+"'";
	        PreparedStatement cmd = kn.cn.prepareStatement(sql);
	       
	        ResultSet rs = cmd.executeQuery();
	        if(rs.next()) {
	            count = rs.getInt("total");
	        }
	        rs.close();
	        kn.cn.close();
	    } catch (Exception e) {
	    }
	    return count;
	}
	public int xoaHang(Long mahang) throws Exception {
		
		KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "delete from MatHang where IDhang = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setLong(1, mahang);
         int affrow = cmd.executeUpdate();
        
         return affrow;	
	}
	public int updateHang(Long idhang, Long idloai, String tenhang, 
			String mota, Long gia, String anh,Long soluong) throws Exception{
		KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "update MatHang\r\n"
        		+ "set	IDloai = ?,	tenhang = ?, mota = ?, gia = ?, anh = ?,soluong = ?\r\n"
        		+ "where IDhang = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setLong(1, idloai);
        cmd.setString(2, tenhang);
        cmd.setString(3, mota);
        cmd.setLong(4, gia);
        cmd.setString(5, anh);
        cmd.setLong(6, soluong);
        cmd.setLong(7, idhang);
        
        int affrows = cmd.executeUpdate();
        return affrows;
	}
	
	public int insertHang( Long idloai, String tenhang, 
			String mota, Long gia, String anh,Long soluong) throws Exception{
		KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "insert into MatHang(IDloai,tenhang,mota,gia,anh,soluong)\r\n"
        		+ "values (?,?,?, ?,?,?)";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setLong(1, idloai);
        cmd.setString(2, tenhang);
        cmd.setString(3, mota);
        cmd.setLong(4, gia);
        cmd.setString(5, anh);
        cmd.setLong(6, soluong);
        
        int affrows = cmd.executeUpdate();
        return affrows;
	}
	public int checktrung(Long mh)throws Exception {
		KetNoi kn = new KetNoi();
        kn.ketNoi();
        
        String sql = "select * from MatHang where IDhang=?";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		cmd.setLong(1, mh);
		ResultSet rs = cmd.executeQuery();
		if(rs.next()==false) 
			return 1;
		else
			return 0;
	}
}
