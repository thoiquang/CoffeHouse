package MatHangModal;

public class MatHang {
	Long idhang;
	Long idloai;
	String tenhang;
	String mota;
	Long gia;
	String anh;
	Long soluong;
	public MatHang(Long idhang, Long idloai, String tenhang, String mota, Long gia, String anh, Long soluong) {
		super();
		this.idhang = idhang;
		this.idloai = idloai;
		this.tenhang = tenhang;
		this.mota = mota;
		this.gia = gia;
		this.anh = anh;
		this.soluong = soluong;
	}
	public MatHang() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getSoluong() {
		return soluong;
	}
	public void setSoluong(Long soluong) {
		this.soluong = soluong;
	}
	public Long getIdhang() {
		return idhang;
	}
	public void setIdhang(Long idhang) {
		this.idhang = idhang;
	}
	public Long getIdloai() {
		return idloai;
	}
	public void setIdloai(Long idloai) {
		this.idloai = idloai;
	}
	public String getTenhang() {
		return tenhang;
	}
	public void setTenhang(String tenhang) {
		this.tenhang = tenhang;
	}
	public String getMota() {
		return mota;
	}
	public void setMota(String mota) {
		this.mota = mota;
	}
	public Long getGia() {
		return gia;
	}
	public void setGia(Long gia) {
		this.gia = gia;
	}
	public String getAnh() {
		return anh;
	}
	public void setAnh(String anh) {
		this.anh = anh;
	}
	
}
