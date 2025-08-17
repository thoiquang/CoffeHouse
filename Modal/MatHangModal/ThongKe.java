package MatHangModal;

public class ThongKe {
	String tenhang;
	String anh;
	Long daban;
	public ThongKe() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ThongKe(String tenhang, String anh, Long daban) {
		super();
		this.tenhang = tenhang;
		this.anh = anh;
		this.daban = daban;
	}
	public String getTenhang() {
		return tenhang;
	}
	public void setTenhang(String tenhang) {
		this.tenhang = tenhang;
	}
	public String getAnh() {
		return anh;
	}
	public void setAnh(String anh) {
		this.anh = anh;
	}
	public Long getDaban() {
		return daban;
	}
	public void setDaban(Long daban) {
		this.daban = daban;
	}
	
}
