package LoaiHangModal;

import java.util.ArrayList;

public class LoaiHangBO {
	LoaiHangDAO ldao = new LoaiHangDAO();
	public ArrayList<LoaiHang> getloai() throws Exception{
		return ldao.getloai();
	}
	public int xoaloai(Long maloai)throws Exception{
		return ldao.xoaloai(maloai);
	}
	public int updateloai(Long maloai,String tenloai) throws Exception{
		return ldao.updateloai(maloai, tenloai);
	}
	public int insertloai(String tenloai) throws Exception{
		return ldao.insertloai(tenloai);
	}
	
}
