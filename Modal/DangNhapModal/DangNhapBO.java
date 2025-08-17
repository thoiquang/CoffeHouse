package DangNhapModal;

import java.util.ArrayList;

public class DangNhapBO {
	DangNhapDAO dao = new DangNhapDAO();
	public DangNhap checkdn(String un,String pass) throws Exception{
		return dao.checkdn(un, pass);
		
	}
	public ArrayList<DangNhap> getdangnhap()throws Exception{
		return dao.getdangnhap();
	}
	public int insertdangnhap(String un,String pass,Boolean q) throws Exception{
		return dao.insertdangnhap(un, pass, q);
	}
	public int deletedangnhap(String un) throws Exception{
		return dao.deletedangnhap(un);
	}
	public int updatedangnhap(String un,String pass,Boolean q) throws Exception{
		return dao.updatedangnhap(un, pass, q);
	}
	public int kttrung(String un) throws Exception{
		return dao.kttrung(un);
	}
}
