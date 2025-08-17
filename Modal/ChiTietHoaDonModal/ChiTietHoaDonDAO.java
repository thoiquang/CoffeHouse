package ChiTietHoaDonModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;


import KetNoiModal.KetNoi;

public class ChiTietHoaDonDAO {
	public ArrayList<ChiTietHoaDon> getchitiethoadonbyidhoadon(Long idhoadon)throws Exception{
		ArrayList<ChiTietHoaDon> ds = new ArrayList<ChiTietHoaDon>();
		try {
			KetNoi kn = new KetNoi();
			kn.ketNoi();
			String sql = "select c.IDchitiethoadon,c.IDhoadon,m.IDhang,m.tenhang,m.gia,c.soluongmua,m.anh\r\n"
					+ "from ChiTietHoaDon c inner join MatHang m on c.IDhang=m.IDhang	\r\n"
					+ "where IDhoadon = ?";
			PreparedStatement cmd = kn.cn.prepareStatement(sql);
			cmd.setLong(1, idhoadon);
			ResultSet rs = cmd.executeQuery();
	    	while(rs.next()) {
		    	
		    	Long idchitiethoadon = rs.getLong("IDchitiethoadon");
		    	Long idHoadon = rs.getLong("IDhoadon");
		    	Long idhang = rs.getLong("IDhang");
		    	String tenhang = rs.getString("tenhang");		    	
		    	Long gia = rs.getLong("gia");
		    	Long soluongmua = rs.getLong("soluongmua");
		    	String anh = rs.getString("anh");
		    	
		    	ds.add(new ChiTietHoaDon(idchitiethoadon, idHoadon, idhang, tenhang, gia, soluongmua, anh));
		    	
		    }
	    	rs.close();
			kn.cn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ds;
	}
	public int insertChiTietHoaDon(String tenhang,Long soluongmua,Long idhoadon)throws Exception{
		KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "insert into ChiTietHoaDon(IDhang,soluongmua,IDhoadon)		\r\n"
        		+ "values ((select IDhang from MatHang where tenhang = ? ),?,?)";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, tenhang);
        cmd.setLong(2, soluongmua);
        cmd.setLong(3, idhoadon);
        			
        int affrows = cmd.executeUpdate();
        return affrows;
	}
	public int updateChiTietHoaDon(Long soluongmua,Long idchitiethoadon) throws Exception {
		KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "update ChiTietHoaDon set soluongmua  = ? where IDchitiethoadon = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setLong(1, soluongmua);
        cmd.setLong(2, idchitiethoadon);
        			
        int affrows = cmd.executeUpdate();
        return affrows;
	}
	public int xoaChiTietHoaDon(Long id)throws Exception {
		KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "delete ChiTietHoaDon where IDchitiethoadon = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setLong(1, id);
      
        			
        int affrows = cmd.executeUpdate();
        return affrows;
	}
}
