package LoaiHangModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import KetNoiModal.KetNoi;



public class LoaiHangDAO {
	public ArrayList<LoaiHang> getloai() throws Exception{
	     ArrayList<LoaiHang> ds= new ArrayList<LoaiHang>();
	     try {
	 		KetNoi kn = new KetNoi();
	 		kn.ketNoi();
	 		String sql = "select * from LoaiHang";
	 		PreparedStatement cmd = kn.cn.prepareStatement(sql);
	 		ResultSet rs = cmd.executeQuery();
	 	    while(rs.next()) {
	 	    	
	 	    	String maloai =  rs.getString("IDloai");
	 	    	String tenloai = rs.getString("tenloai");
	 	    	
	 	    	
	 	    	
	 	    	ds.add(new LoaiHang(maloai, tenloai));
	 	    }
	 		rs.close();
	 		kn.cn.close();
	 		
	 	} catch (Exception e) {
	 		e.printStackTrace();
	 	}
	     return ds;
	    }
	
	public int xoaloai(Long maloai)throws Exception{
    	KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "delete from LoaiHang where IDloai = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setLong(1, maloai);
        int affrows = cmd.executeUpdate();
        return affrows;
    }
	public int updateloai(Long maloai,String tenloai) throws Exception{
    	KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "update  LoaiHang set tenloai = ? where IDloai = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, tenloai);
        cmd.setLong(2, maloai);
        int affrows = cmd.executeUpdate();
        return affrows;
    }
	public int insertloai(String tenloai) throws Exception {
    	KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "insert into LoaiHang(tenloai) values (?)";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        
        cmd.setString(1, tenloai);
        
        int affrows = cmd.executeUpdate();
        return affrows;
    }
	
}
