package MatHangModal;

import java.util.ArrayList;

public class MatHangBO {
	MatHangDAO mddao = new MatHangDAO();
	
	public ArrayList<MatHang> getmathang() throws Exception{
		return mddao.getmathang();
	}
	public ArrayList<MatHang> timhang(String key) throws Exception{
		return mddao.timhang(key);
	}
	public ArrayList<MatHang> timhangbyloai(String key) throws Exception{
		return mddao.timhangbyloai(key);
	}
	public int counthang()throws Exception{
		return mddao.counthang();
	}
	public int countSachByMaLoai(String maLoai) throws Exception{
		return mddao.countSachByMaLoai(maLoai);
	}
	public int xoaHang(Long mahang) throws Exception{
		return mddao.xoaHang(mahang);
	}
	public int updateHang(Long idhang, Long idloai, String tenhang, 
			String mota, Long gia, String anh,Long soluong) throws Exception{
		return mddao.updateHang(idhang, idloai, tenhang, mota, gia, anh,soluong);
	}
	public int insertHang( Long idloai, String tenhang, 
			String mota, Long gia, String anh,Long soluong) throws Exception{
		return mddao.insertHang(idloai, tenhang, mota, gia, anh,soluong);
	}
	public int checktrung(Long mh)throws Exception{
		return mddao.checktrung(mh);
	}
	public ArrayList<ThongKe> thongke()throws Exception{
		return mddao.thongke();
	}
}
