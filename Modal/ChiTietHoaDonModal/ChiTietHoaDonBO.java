package ChiTietHoaDonModal;

import java.util.ArrayList;

public class ChiTietHoaDonBO {
	ChiTietHoaDonDAO cdao = new ChiTietHoaDonDAO();
	public ArrayList<ChiTietHoaDon> getchitiethoadonbyidhoadon(Long idhoadon)throws Exception{
		return cdao.getchitiethoadonbyidhoadon(idhoadon);
	}
	public int insertChiTietHoaDon(String tenhang,Long soluongmua,Long idhoadon)throws Exception{
		return cdao.insertChiTietHoaDon(tenhang, soluongmua, idhoadon);
		
	}
	public int updateChiTietHoaDon(Long soluongmua,Long idchitiethoadon) throws Exception{
		return cdao.updateChiTietHoaDon(soluongmua, idchitiethoadon);
		
	}
	public int xoaChiTietHoaDon(Long id)throws Exception{
		return cdao.xoaChiTietHoaDon(id);
	}
	
}
