package ChiTietHoaDonModal;

public class ChiTietHoaDon {
	Long idchitiethoadon;
	Long idhoadon;
	Long idhang;
	String tenhang;
	Long gia;
	Long soluongmua;
	String anh;
	public ChiTietHoaDon() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public String getAnh() {
		return anh;
	}

	public void setAnh(String anh) {
		this.anh = anh;
	}

	public ChiTietHoaDon(Long idchitiethoadon, Long idhoadon, Long idhang, String tenhang, Long gia, Long soluongmua,
			String anh) {
		super();
		this.idchitiethoadon = idchitiethoadon;
		this.idhoadon = idhoadon;
		this.idhang = idhang;
		this.tenhang = tenhang;
		this.gia = gia;
		this.soluongmua = soluongmua;
		this.anh = anh;
	}

	public Long getIdchitiethoadon() {
		return idchitiethoadon;
	}
	public void setIdchitiethoadon(Long idchitiethoadon) {
		this.idchitiethoadon = idchitiethoadon;
	}
	public Long getIdhoadon() {
		return idhoadon;
	}
	public void setIdhoadon(Long idhoadon) {
		this.idhoadon = idhoadon;
	}
	public Long getIdhang() {
		return idhang;
	}
	public void setIdhang(Long idhang) {
		this.idhang = idhang;
	}
	public String getTenhang() {
		return tenhang;
	}
	public void setTenhang(String tenhang) {
		this.tenhang = tenhang;
	}
	public Long getGia() {
		return gia;
	}
	public void setGia(Long gia) {
		this.gia = gia;
	}
	public Long getSoluongmua() {
		return soluongmua;
	}
	public void setSoluongmua(Long soluongmua) {
		this.soluongmua = soluongmua;
	}
	
}
