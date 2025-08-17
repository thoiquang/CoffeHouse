package HoaDonModal;

import java.sql.Timestamp;
import java.util.ArrayList;


public class HoaDonBO {
	HoaDonDAO hdao = new HoaDonDAO();
	public ArrayList<HoaDon> gethoadon() throws Exception{
		return hdao.gethoadon();
	}
	public ArrayList<HoaDon> gethoadonbyid(Long id) throws Exception{
		return hdao.gethoadonbyid(id);
	}
	public ArrayList<HoaDon> search(String key)throws Exception{
		return hdao.search(key);
	}
	public Long insertHoaDon(String tenkhachhang, Timestamp ngaymua) throws Exception {
	    return hdao.insertHoaDon(tenkhachhang, ngaymua);
	}
	public int updateHoaDon(Long idhoadon) throws Exception {
		return hdao.updateHoaDon(idhoadon);
	}
	public int xoaHoaDon(Long idhoadon)throws Exception{
		return hdao.xoaHoaDon(idhoadon);
	}
	
}
