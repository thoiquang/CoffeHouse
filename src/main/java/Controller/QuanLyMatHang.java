package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import LoaiHangModal.LoaiHang;
import LoaiHangModal.LoaiHangBO;
import MatHangModal.MatHang;
import MatHangModal.MatHangBO;

/**
 * Servlet implementation class QuanLyMatHang
 */
@WebServlet("/QuanLyMatHang")
public class QuanLyMatHang extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public QuanLyMatHang() {
        super();
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            request.setCharacterEncoding("utf-8");
            response.setCharacterEncoding("utf-8");
            
            LoaiHangBO lbo = new LoaiHangBO();
            MatHangBO mbo = new MatHangBO();			 
            request.setAttribute("dsloai", lbo.getloai());
            String idhang = request.getParameter("idhang");			
            String add = request.getParameter("them");            
            if(idhang != null) {
                try {
                    Long IDhang = Long.valueOf(idhang);
                    String idloai = request.getParameter("idloai");
                    String tenhang = request.getParameter("tenhang");
                    String mota = request.getParameter("mota");
                    String gia = request.getParameter("gia");
                    String soluong = request.getParameter("soluong");
                    
                    // Kiểm tra các tham số bắt buộc
                    if(idloai == null || idloai.isEmpty() ||
                       tenhang == null || tenhang.isEmpty() ||
                       gia == null || gia.isEmpty() ||
                       soluong == null || soluong.isEmpty()) {
                        request.setAttribute("tb", "Thông tin cần điền đầy đủ.");
                        RequestDispatcher rd = request.getRequestDispatcher("QuanLyMatHang");
                        rd.forward(request, response);
                        return;
                    }

                    Long IDloai = null, g = null, sl = null;
                    try {
                        IDloai = Long.valueOf(idloai);
                        g = Long.valueOf(gia);
                        sl = Long.valueOf(soluong);
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                        request.setAttribute("tb", "Giá hoặc số lượng không hợp lệ.");
                        RequestDispatcher rd = request.getRequestDispatcher("QuanLyMatHang");
                        rd.forward(request, response);
                        return;
                    }
                    
                    String anh = request.getParameter("anh"); // Nếu có xử lý ảnh
                    MatHang m = new MatHang(IDhang, IDloai, tenhang, mota, g, anh, sl);
                    ArrayList<LoaiHang> dsloai = lbo.getloai();
                    request.setAttribute("dsloai", dsloai);
                    request.setAttribute("hang", m);
                    
                    RequestDispatcher rd = request.getRequestDispatcher("ThemSuaHang.jsp");
                    rd.forward(request, response);
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    request.setAttribute("tb", "ID hàng không hợp lệ.");
                    RequestDispatcher rd = request.getRequestDispatcher("QuanLyMatHang");
                    rd.forward(request, response);
                } catch (Exception e) {
                    e.printStackTrace();
                    request.setAttribute("tb", "Đã xảy ra lỗi khi xử lý yêu cầu.");
                    RequestDispatcher rd = request.getRequestDispatcher("QuanLyMatHang");
                    rd.forward(request, response);
                }
            } else if(add != null) {
                ArrayList<LoaiHang> dsloai = lbo.getloai();
                request.setAttribute("dsloai", dsloai);
                
                RequestDispatcher rdAdd = request.getRequestDispatcher("ThemSuaHang.jsp");
                rdAdd.forward(request, response);
            } else {
                ArrayList<MatHang> dshang = mbo.getmathang();
                String key = request.getParameter("key");
                if(key != null && !key.trim().isEmpty()) {
                    dshang = mbo.timhang(key.trim());
                }
                request.setAttribute("ds", dshang);

                RequestDispatcher rd = request.getRequestDispatcher("QuanLyHang.jsp");
                rd.forward(request, response); 
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("tb", "Đã xảy ra lỗi khi xử lý yêu cầu.");
            RequestDispatcher rd = request.getRequestDispatcher("QuanLyMatHang");
            rd.forward(request, response);
        }
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

}
