package HoaDonModal;

import java.sql.Timestamp;

public class HoaDon {
	Long IDhoadon;
	String tenkhachhang;
	Timestamp ngaymua;
	Long tongsoluong;
	Long tonggia;
	Long thanhtien;
	Long trangthai;
	public HoaDon() {
		super();
		// TODO Auto-generated constructor stub
	}
	public HoaDon(Long iDhoadon, String tenkhachhang, Timestamp ngaymua, Long tongsoluong, Long tonggia, Long thanhtien,
			Long trangthai) {
		super();
		IDhoadon = iDhoadon;
		this.tenkhachhang = tenkhachhang;
		this.ngaymua = ngaymua;
		this.tongsoluong = tongsoluong;
		this.tonggia = tonggia;
		this.thanhtien = thanhtien;
		this.trangthai = trangthai;
	}
	public Long getIDhoadon() {
		return IDhoadon;
	}
	public void setIDhoadon(Long iDhoadon) {
		IDhoadon = iDhoadon;
	}
	public String getTenkhachhang() {
		return tenkhachhang;
	}
	public void setTenkhachhang(String tenkhachhang) {
		this.tenkhachhang = tenkhachhang;
	}
	public Timestamp getNgaymua() {
		return ngaymua;
	}
	public void setNgaymua(Timestamp ngaymua) {
		this.ngaymua = ngaymua;
	}
	public Long getTongsoluong() {
		return tongsoluong;
	}
	public void setTongsoluong(Long tongsoluong) {
		this.tongsoluong = tongsoluong;
	}
	public Long getTonggia() {
		return tonggia;
	}
	public void setTonggia(Long tonggia) {
		this.tonggia = tonggia;
	}
	public Long getThanhtien() {
		return thanhtien;
	}
	public void setThanhtien(Long thanhtien) {
		this.thanhtien = thanhtien;
	}
	public Long getTrangthai() {
		return trangthai;
	}
	public void setTrangthai(Long trangthai) {
		this.trangthai = trangthai;
	}
	
	
}
