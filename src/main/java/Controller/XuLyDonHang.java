package Controller;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import HoaDonModal.HoaDonBO;

/**
 * Servlet implementation class XuLyDonHang
 */
@WebServlet("/XuLyDonHang")
public class XuLyDonHang extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public XuLyDonHang() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			request.setCharacterEncoding("utf-8");
			response.setCharacterEncoding("utf-8");
			HttpSession session = request.getSession();
			String msxoa = request.getParameter("msxoa");
			HoaDonBO hbo = new HoaDonBO();
			int kt=0;
			if(msxoa!=null) {
				try {
					Long xoa = Long.valueOf(msxoa);
					int del = hbo.xoaHoaDon(xoa);
					if(del > 0) {
	                    session.setAttribute("tb", "Xóa thành công!");
	                } else {
	                    session.setAttribute("tb", "Xóa không thành công");
	                }
					response.sendRedirect("QuanLyHoaDon");
				} catch (Exception e) {
					e.printStackTrace();
				}
			}else {
				String idhoadon=null,ngaymua=null,tenkhachhang=null;
				DiskFileItemFactory fileItemFactory = new DiskFileItemFactory();
	            ServletFileUpload upload = new ServletFileUpload(fileItemFactory);
	            try {
	            	 List<FileItem> fileItems = upload.parseRequest(request);
	            	 for(FileItem fileItem : fileItems) {
	            		 String tentk = fileItem.getFieldName();
	                        String value = fileItem.getString("UTF-8").trim();
	                        switch(tentk) {
	                            case "id":
	                                if(!value.isEmpty()) {
	                                    idhoadon = value;
	                                    kt = 1;
	                                }
	                                break;
	                            case "ngaymua":
	                                ngaymua = value;
	                                break;
	                            case "tenkhachhang":
	                            	tenkhachhang = value;
	                                break;
	                            
                        	}
                    }
				} catch (Exception e) {
					e.printStackTrace();
					session.setAttribute("tb", "Đã xảy ra lỗi khi xử lý dữ liệu.");
	                response.sendRedirect("QuanLyHoaDon");
	                return;
				}
	            try {
					Long IDhoadon = null;
					if(idhoadon != null && !idhoadon.isEmpty()) {
						IDhoadon = Long.valueOf(idhoadon);
						
					}
					if(kt==0) {
						//thêm hóa đơn
						if(tenkhachhang==null || tenkhachhang.isEmpty()) {
							session.setAttribute("tb", "Thông tin cần điền trống.");
	                        response.sendRedirect("QuanLyHoaDon");
	                        return;
						}else {
							Timestamp ngay = new Timestamp(System.currentTimeMillis());
							Long newHoaDonId = hbo.insertHoaDon(tenkhachhang, ngay);
							if(newHoaDonId != null) {
							    session.setAttribute("tb", "Thêm hàng thành công.");
							    // Chuyển hướng đến XemHoaDon.jsp với ID của hóa đơn mới
							response.sendRedirect("XemHoaDon.jsp?idhoadon=" + newHoaDonId);
							} else {
							    session.setAttribute("tb", "Thêm hàng không thành công.");
							    response.sendRedirect("QuanLyHoaDon");
							}
						}
					}else {
						//duyet hoa don;
						int c = hbo.updateHoaDon(IDhoadon);
						if(c > 0) {
                            session.setAttribute("tb", "Duyệt hóa đơn thành công.");
                        } else {
                            session.setAttribute("tb", "Duyệt hóa đơn không thành công.");
                        }
                        response.sendRedirect("QuanLyHoaDon");
					}
				} catch (Exception e) {
					e.printStackTrace();
					session.setAttribute("tb", "Đã xảy ra lỗi khi xử lý dữ liệu.");
	                response.sendRedirect("QuanLyHoaDon");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
