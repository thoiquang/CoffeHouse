package Controller;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import DangNhapModal.DangNhapBO;
import TestMD5.TestMD5;

/**
 * Servlet implementation class XuLyTaiKhoan
 */
@WebServlet("/XuLyTaiKhoan")
public class XuLyTaiKhoan extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public XuLyTaiKhoan() {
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
			DangNhapBO lbo = new DangNhapBO();
			String msxoa = request.getParameter("msxoa");
			if(msxoa!=null) {
				int check = lbo.deletedangnhap(msxoa);
				session.setAttribute("tb", "xóa thành công");
				response.sendRedirect("QuanLyTaiKhoan");  
				
			}else {
				String tendn = request.getParameter("tendn");
				String id=request.getParameter("id");
				String matkhau = request.getParameter("matkhau");
				String quyen = request.getParameter("quyen");
				Boolean q=false;
				
				if (quyen.equals("1")) q=true;
				if(id==null || id.equals("")) {
					 if (tendn.equals("") || matkhau.equals("")) {
			    		 session.setAttribute("tb", "Thông tin cần điền trống ");
						 response.sendRedirect("QuanLyTaiKhoan");
			    	 }else if (lbo.kttrung(tendn)==0) {
			    		 session.setAttribute("tb", "Trùng tên đăng nhập ");
						 response.sendRedirect("QuanLyTaiKhoan");
			    	 } else {
						 	String pass2=matkhau;
						 	TestMD5 md5 = new TestMD5();

				            try {
				    			pass2=md5.convertHashToString(matkhau);
				    		    
				    		} catch (NoSuchAlgorithmException e) {
				    			// TODO Auto-generated catch block
				    			e.printStackTrace();
				    		}
							int check = lbo.insertdangnhap(tendn, pass2,q);
							session.setAttribute("tb", "thêm thành công");
							response.sendRedirect("QuanLyTaiKhoan"); 
							}
				}else {
					String pass2=matkhau;
				 	TestMD5 md5 = new TestMD5();
				 	try {
				 		pass2=md5.convertHashToString(matkhau);
					} catch (NoSuchAlgorithmException  e) {
						e.printStackTrace();
					}
				 	int update = lbo.updatedangnhap(id,pass2,q);
		     		session.setAttribute("tb", "Cập nhật thành công ");
					response.sendRedirect("QuanLyTaiKhoan");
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
