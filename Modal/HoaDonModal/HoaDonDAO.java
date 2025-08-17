package HoaDonModal;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;

import KetNoiModal.KetNoi;


public class HoaDonDAO {
	public ArrayList<HoaDon> gethoadon() throws Exception {
		ArrayList<HoaDon> ds = new ArrayList<HoaDon>();
		try {
			KetNoi kn = new KetNoi();
			kn.ketNoi();
			String sql = "SELECT dbo.HoaDon.IDhoadon, dbo.KhachHang.tenkhachhang, dbo.HoaDon.ngaymua, SUM(dbo.ChiTietHoaDon.soluongmua) AS TongSoLuong, SUM(dbo.MatHang.gia) AS TongGia, SUM(dbo.MatHang.gia * dbo.ChiTietHoaDon.soluongmua) \r\n"
					+ "                  AS ThanhTien,HoaDon.damua\r\n"
					+ "                  \r\n"
					+ "FROM     dbo.ChiTietHoaDon INNER JOIN\r\n"
					+ "                  dbo.HoaDon ON dbo.ChiTietHoaDon.IDhoadon = dbo.HoaDon.IDhoadon INNER JOIN\r\n"
					+ "                  dbo.KhachHang ON dbo.HoaDon.IDkhachhang = dbo.KhachHang.IDkhachhang INNER JOIN\r\n"
					+ "                  dbo.MatHang ON dbo.ChiTietHoaDon.IDhang = dbo.MatHang.IDhang\r\n"
					+ "where HoaDon.damua=0"
					+ "GROUP BY dbo.HoaDon.ngaymua, dbo.KhachHang.tenkhachhang, dbo.HoaDon.IDhoadon,HoaDon.damua";
			PreparedStatement cmd = kn.cn.prepareStatement(sql);
	  
	        
	        ResultSet rs = cmd.executeQuery();
	    	while(rs.next()) {
		    	
		    	Long idhoadon = rs.getLong("IDhoadon");
		    	String tenkhachhang = rs.getString("tenkhachhang");
		    	Timestamp ngaymua = rs.getTimestamp("ngaymua");
		    	Long tongsoluong = rs.getLong("TongSoLuong");
		    	Long gia = rs.getLong("TongGia");
		    	Long thanhtien = rs.getLong("ThanhTien");
		    	Long trangthai = rs.getLong("damua");
		    	ds.add(new HoaDon(idhoadon, tenkhachhang, ngaymua, tongsoluong, gia, thanhtien,trangthai));
		    	
		    	
		    }
	    	rs.close();
			kn.cn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ds;
	}
	public ArrayList<HoaDon> gethoadonbyid(Long id) throws Exception {
		ArrayList<HoaDon> ds = new ArrayList<HoaDon>();
		
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "SELECT dbo.HoaDon.IDhoadon, dbo.KhachHang.tenkhachhang, dbo.HoaDon.ngaymua, SUM(dbo.ChiTietHoaDon.soluongmua) AS TongSoLuong, SUM(dbo.MatHang.gia) AS TongGia, SUM(dbo.MatHang.gia * dbo.ChiTietHoaDon.soluongmua) \r\n"
				+ "                  AS ThanhTien,HoaDon.damua\r\n"
				+ "FROM     dbo.ChiTietHoaDon INNER JOIN\r\n"
				+ "                  dbo.HoaDon ON dbo.ChiTietHoaDon.IDhoadon = dbo.HoaDon.IDhoadon INNER JOIN\r\n"
				+ "                  dbo.KhachHang ON dbo.HoaDon.IDkhachhang = dbo.KhachHang.IDkhachhang INNER JOIN\r\n"
				+ "                  dbo.MatHang ON dbo.ChiTietHoaDon.IDhang = dbo.MatHang.IDhang\r\n"
				+ "WHERE  (dbo.HoaDon.damua = 0) and   HoaDon.IDhoadon = ?			\r\n"
				+ "GROUP BY dbo.HoaDon.ngaymua, dbo.KhachHang.tenkhachhang, dbo.HoaDon.IDhoadon,HoaDon.damua";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		cmd.setLong(1, id);
        
        ResultSet rs = cmd.executeQuery();
    	while(rs.next()) {
	    	
    		Long idhoadon = rs.getLong("IDhoadon");
	    	String tenkhachhang = rs.getString("tenkhachhang");
	    	Timestamp ngaymua = rs.getTimestamp("ngaymua");
	    	Long tongsoluong = rs.getLong("TongSoLuong");
	    	Long gia = rs.getLong("TongGia");
	    	Long thanhtien = rs.getLong("ThanhTien");
	    	Long trangthai = rs.getLong("damua");
	    	ds.add(new HoaDon(idhoadon, tenkhachhang, ngaymua, tongsoluong, gia, thanhtien,trangthai));
	    	
	    	
	    }
    	rs.close();
		kn.cn.close();
		
		return ds;
	}
	public ArrayList<HoaDon> search(String key)throws Exception{
		ArrayList<HoaDon> ds = new ArrayList<HoaDon>();
		try {
			KetNoi kn = new KetNoi();
			kn.ketNoi();
			String sql = "SELECT dbo.HoaDon.IDhoadon, dbo.KhachHang.tenkhachhang, dbo.HoaDon.ngaymua, SUM(dbo.ChiTietHoaDon.soluongmua) AS TongSoLuong, SUM(dbo.MatHang.gia) AS TongGia, SUM(dbo.MatHang.gia * dbo.ChiTietHoaDon.soluongmua) \r\n"
					+ "                  AS ThanhTien,HoaDon.damua					\r\n"
					+ "FROM     dbo.ChiTietHoaDon INNER JOIN\r\n"
					+ "                  dbo.HoaDon ON dbo.ChiTietHoaDon.IDhoadon = dbo.HoaDon.IDhoadon INNER JOIN\r\n"
					+ "                  dbo.KhachHang ON dbo.HoaDon.IDkhachhang = dbo.KhachHang.IDkhachhang INNER JOIN\r\n"
					+ "                  dbo.MatHang ON dbo.ChiTietHoaDon.IDhang = dbo.MatHang.IDhang\r\n"
					+ "WHERE  (dbo.HoaDon.damua = 0) and KhachHang.tenkhachhang like N'%"+key+"%'		\r\n"
					+ "GROUP BY dbo.HoaDon.ngaymua, dbo.KhachHang.tenkhachhang, dbo.HoaDon.IDhoadon,HoaDon.damua";
			PreparedStatement cmd = kn.cn.prepareStatement(sql);
	  
	        
	        ResultSet rs = cmd.executeQuery();
	    	while(rs.next()) {
		    	
	    		Long idhoadon = rs.getLong("IDhoadon");
		    	String tenkhachhang = rs.getString("tenkhachhang");
		    	Timestamp ngaymua = rs.getTimestamp("ngaymua");
		    	Long tongsoluong = rs.getLong("TongSoLuong");
		    	Long gia = rs.getLong("TongGia");
		    	Long thanhtien = rs.getLong("ThanhTien");
		    	Long trangthai = rs.getLong("damua");
		    	ds.add(new HoaDon(idhoadon, tenkhachhang, ngaymua, tongsoluong, gia, thanhtien,trangthai));
		    	
		    	
		    }
	    	rs.close();
			kn.cn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ds;
	}
	public Long insertHoaDon(String tenkhachhang, Timestamp ngaymua) throws Exception {
	    Long generatedId = null;
	    KetNoi kn = new KetNoi();
	    kn.ketNoi();
	    String sql = "INSERT INTO HoaDon(IDkhachhang, ngaymua, damua) VALUES ((SELECT IDkhachhang FROM KhachHang WHERE tenkhachhang = ?), ?, 0)";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
	    cmd.setString(1, tenkhachhang);
	    cmd.setTimestamp(2, ngaymua);
	    int affrows = cmd.executeUpdate();
	    if (affrows > 0) {
	        ResultSet rs = cmd.getGeneratedKeys();
	        if (rs.next()) {
	            generatedId = rs.getLong(1);
	        }
	        rs.close();
	    }
	    kn.cn.close();
	    return generatedId;
	}
	public int updateHoaDon(Long idhoadon) throws Exception {
		KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "update HoaDon set damua = 1 where IDhoadon = ?	";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setLong(1, idhoadon);
      
        			
        int affrows = cmd.executeUpdate();
        return affrows;
	}
	public int xoaHoaDon(Long idhoadon)throws Exception{
		KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "delete ChiTietHoaDon where IDhoadon = ?"
        		+ "	delete HoaDon where IDhoadon = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setLong(1, idhoadon);
        cmd.setLong(2, idhoadon);
        			
        int affrows = cmd.executeUpdate();
        return affrows;
	}
}
