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

@WebServlet("/QuanLyLoaiHang")
public class QuanLyLoaiHang extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public QuanLyLoaiHang() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            request.setCharacterEncoding("utf-8");
            response.setCharacterEncoding("utf-8");
            LoaiHangBO lbo = new LoaiHangBO();
            String idloai = request.getParameter("idloai");
            String add = request.getParameter("them");

            if (add != null) {
                // Prepare for add
                request.setAttribute("loai", new LoaiHang(null, ""));
                RequestDispatcher rd = request.getRequestDispatcher("ThemSuaLoai.jsp");
                rd.forward(request, response);
            } else if (idloai != null) {
                Long IDloai = Long.valueOf(idloai);
                ArrayList<LoaiHang> dsloai = lbo.getloai();
                LoaiHang l = null;
                for (LoaiHang item : dsloai) {
                    if (item.getIdloai().equals(IDloai)) {
                        l = item;
                        break;
                    }
                }
                if (l == null) {
                    request.setAttribute("tb", "Không tìm thấy loại hàng.");
                    RequestDispatcher rd = request.getRequestDispatcher("QuanLyLoai.jsp");
                    rd.forward(request, response);
                    return;
                }
                request.setAttribute("dsloai", dsloai);
                request.setAttribute("loai", l);
                RequestDispatcher rd = request.getRequestDispatcher("ThemSuaLoai.jsp");
                rd.forward(request, response);
            } else {
                ArrayList<LoaiHang> dsloai = lbo.getloai();
                request.setAttribute("dsloai", dsloai);
                RequestDispatcher rd = request.getRequestDispatcher("QuanLyLoai.jsp");
                rd.forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("tb", "Đã xảy ra lỗi khi xử lý yêu cầu.");
            RequestDispatcher rd = request.getRequestDispatcher("QuanLyLoai.jsp");
            rd.forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            request.setCharacterEncoding("utf-8");
            response.setCharacterEncoding("utf-8");
            LoaiHangBO lbo = new LoaiHangBO();
            String idloai = request.getParameter("idloai");
            String tenloai = request.getParameter("tenloai");

            if (tenloai == null || tenloai.isEmpty()) {
                request.setAttribute("tb", "Thông tin cần điền đầy đủ.");
                Long IDloai = null;
                try {
                    if (idloai != null && !idloai.isEmpty()) {
                        IDloai = Long.valueOf(idloai);
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
                LoaiHang l = new LoaiHang(IDloai, tenloai);
                ArrayList<LoaiHang> dsloai = lbo.getloai();
                request.setAttribute("dsloai", dsloai);
                request.setAttribute("loai", l);
                RequestDispatcher rd = request.getRequestDispatcher("ThemSuaLoai.jsp");
                rd.forward(request, response);
                return;
            }

            Long IDloai = null;
            try {
                if (idloai != null && !idloai.isEmpty()) {
                    IDloai = Long.valueOf(idloai);
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
                request.setAttribute("tb", "ID không hợp lệ.");
                RequestDispatcher rd = request.getRequestDispatcher("ThemSuaLoai.jsp");
                rd.forward(request, response);
                return;
            }

            LoaiHang l = new LoaiHang(IDloai, tenloai);
            if (IDloai == null) {
                // Assume LoaiHangBO has add method; add it if not
                lbo.add(l);
            } else {
                // Assume LoaiHangBO has update method; add it if not
                lbo.update(l);
            }
            response.sendRedirect("QuanLyLoaiHang");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("tb", "Đã xảy ra lỗi khi xử lý yêu cầu.");
            RequestDispatcher rd = request.getRequestDispatcher("ThemSuaLoai.jsp");
            rd.forward(request, response);
        }
    }
}