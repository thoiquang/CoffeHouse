package DangNhapModal;

public class DangNhap {
	String tendangnhap;
	String matkhau;
	Boolean quyen;
	public DangNhap() {
		super();
		// TODO Auto-generated constructor stub
	}
	public DangNhap(String tendangnhap, String matkhau, Boolean quyen) {
		super();
		this.tendangnhap = tendangnhap;
		this.matkhau = matkhau;
		this.quyen = quyen;
	}
	public String getTendangnhap() {
		return tendangnhap;
	}
	public void setTendangnhap(String tendangnhap) {
		this.tendangnhap = tendangnhap;
	}
	public String getMatkhau() {
		return matkhau;
	}
	public void setMatkhau(String matkhau) {
		this.matkhau = matkhau;
	}
	public Boolean getQuyen() {
		return quyen;
	}
	public void setQuyen(Boolean quyen) {
		this.quyen = quyen;
	}
	
	
}
