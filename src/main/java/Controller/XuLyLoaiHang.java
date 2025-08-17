package Controller;

import java.io.IOException;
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

import LoaiHangModal.LoaiHangBO;

/**
 * Servlet implementation class XuLyLoaiHang
 */
@WebServlet("/XuLyLoaiHang")
public class XuLyLoaiHang extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public XuLyLoaiHang() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
        response.setCharacterEncoding("utf-8");
        HttpSession session = request.getSession();
        String msxoa = request.getParameter("msxoa");
        LoaiHangBO lbo = new LoaiHangBO();
        if(msxoa!=null) {
        	try {
				Long xoa = Long.valueOf(msxoa);
				int del = lbo.xoaloai(xoa);
                if(del > 0) {
                    session.setAttribute("tb", "Xóa thành công!");
                } else {
                    session.setAttribute("tb", "Xóa không thành công");
                }
                response.sendRedirect("QuanLyLoaiHang");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
                session.setAttribute("tb", "Đã xảy ra lỗi khi xóa hàng.");
                response.sendRedirect("QuanLyLoaiHang");
			}
        }else {
        	String idloai=null,tenloai=null;
        	int kt=0;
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
                                 idloai = value;
                                 kt = 1;
                             }
                             break;                                                                          
                         case "tenloai":
                             tenloai = value;
                             break;                        
                     }
            	 }
			} catch (Exception e) {
				 e.printStackTrace();
                session.setAttribute("tb", "Đã xảy ra lỗi khi xử lý dữ liệu.");
                response.sendRedirect("QuanLyLoaiHang");
                return;
			}
            
            try {
            	Long IDloai = null;
            	if (idloai != null && !idloai.trim().isEmpty()) {
            	    try {
            	        IDloai = Long.valueOf(idloai);
            	    } catch (NumberFormatException e) {
            	        session.setAttribute("tb", "ID loại không hợp lệ.");
            	        response.sendRedirect("QuanLyLoaiHang");
            	        return;
            	    }
            	}
            	if (kt == 0) {
            	    // Thêm loại hàng
            	    if (tenloai == null || tenloai.trim().isEmpty()) {
            	        session.setAttribute("tb", "Tên loại hàng không được để trống.");
            	        response.sendRedirect("QuanLyLoaiHang");
            	        return;
            	    } else {
            	        try {
            	            // Gọi phương thức thêm loại hàng
            	            int c = lbo.insertloai(tenloai);
            	            if (c > 0) {
            	                session.setAttribute("tb", "Thêm loại hàng thành công.");
            	            } else {
            	                session.setAttribute("tb", "Thêm loại hàng không thành công.");
            	            }
            	        } catch (Exception e) {
            	            // Ghi log lỗi (nếu cần) và hiển thị thông báo lỗi
            	            session.setAttribute("tb", "Đã xảy ra lỗi trong quá trình thêm loại hàng: " + e.getMessage());
            	        }	
            	        response.sendRedirect("QuanLyLoaiHang");
            	    }
            	}else {
					//update
					if(tenloai == null || tenloai.isEmpty()) {
						session.setAttribute("tb", "Thông tin cần điền trống.");
                        response.sendRedirect("QuanLyLoaiHang");
                        return;
					}else {
						int c = lbo.updateloai(IDloai, tenloai);
						if(c > 0) {
                            session.setAttribute("tb", "Thêm hàng thành công.");
                        } else {
                            session.setAttribute("tb", "Thêm hàng không thành công.");
                        }
                        response.sendRedirect("QuanLyLoaiHang");
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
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
