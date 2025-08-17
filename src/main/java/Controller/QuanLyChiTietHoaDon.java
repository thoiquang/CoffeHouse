// QuanLyChiTietHoaDon.java
package Controller;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import ChiTietHoaDonModal.ChiTietHoaDon;
import ChiTietHoaDonModal.ChiTietHoaDonBO;
import HoaDonModal.HoaDon;
import HoaDonModal.HoaDonBO;
import MatHangModal.MatHang;
import MatHangModal.MatHangBO;

@WebServlet("/QuanLyChiTietHoaDon")
public class QuanLyChiTietHoaDon extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public QuanLyChiTietHoaDon() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Đặt mã hóa ký tự
            request.setCharacterEncoding("utf-8");
            response.setCharacterEncoding("utf-8");

            // Lấy session để lưu thông báo
            HttpSession session = request.getSession();

            // Lấy các tham số từ request
            String action = request.getParameter("action");
            String macthd = request.getParameter("macthd");
            String soluong = request.getParameter("soluong");
           
            String idhoadonStr = request.getParameter("idhoadon");

            ChiTietHoaDonBO cbo = new ChiTietHoaDonBO();
            HoaDonBO hbo = new HoaDonBO();

            Long idhoadon = null;
            if(idhoadonStr != null && !idhoadonStr.trim().isEmpty()) {
                try {
                    idhoadon = Long.valueOf(idhoadonStr);
                } catch(NumberFormatException e) {
                    e.printStackTrace();
                    session.setAttribute("tb", "Mã hóa đơn không hợp lệ.");
                    response.sendRedirect("QuanLyHoaDon");
                    return;
                }
            } else {
                session.setAttribute("tb", "Thiếu thông tin mã hóa đơn.");
                response.sendRedirect("QuanLyHoaDon");
                return;
            }

            // Xử lý các hành động
            if("updateQuantity".equals(action)) {
                if(macthd != null && !macthd.trim().isEmpty() && soluong != null && !soluong.trim().isEmpty()) {
                    try {
                        Long ma = Long.valueOf(macthd);
                        Long sl = Long.valueOf(soluong);
                        int result = cbo.updateChiTietHoaDon(sl, ma);
                        if (result > 0) {
                            session.setAttribute("tb", "Cập nhật số lượng thành công!");
                        } else {
                            session.setAttribute("tb", "Cập nhật số lượng không thành công.");
                        }
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                        session.setAttribute("tb", "Giá trị nhập vào không hợp lệ.");
                    }
                } else {
                    session.setAttribute("tb", "Thiếu thông tin cần thiết để cập nhật.");
                }
                response.sendRedirect("QuanLyChiTietHoaDon?idhoadon=" + idhoadon);
                return;
            }
            MatHangBO mbo = new MatHangBO();
            ArrayList<MatHang> dshang = mbo.getmathang();
            request.setAttribute("dshang", dshang);
            if ("add".equalsIgnoreCase(action))  {
                // Xử lý thêm hàng mới (nếu cần triển khai thêm)
            	String soluongmuaStr = request.getParameter("soluongmua");
                String idhoadonstr = request.getParameter("idhoadon");
            	String tenhang = request.getParameter("tenhang");
            	if (tenhang == null || tenhang.isEmpty() || soluongmuaStr == null || soluongmuaStr.isEmpty() || idhoadonstr == null || idhoadonstr.isEmpty()) {
                    session.setAttribute("tb", "Thông tin cần điền trống.");
                    response.sendRedirect("QuanLyChiTietHoaDon?idhoadon=" + idhoadonStr);
                    return;
                }else {
                	Long sl = null;
                	Long ID = null;
                	try {
						sl = Long.valueOf(soluongmuaStr);
						ID = Long.valueOf(idhoadonstr);
					} catch (NumberFormatException e) {
						e.printStackTrace();
						session.setAttribute("tb", "Số lượng không hợp lệ.");
                        response.sendRedirect("QuanLyChiTietHoaDon?idhoadon=" + idhoadonstr);
                        return;
					}
                	int c = cbo.insertChiTietHoaDon(tenhang, sl, ID);
                	if(c > 0) {
                        session.setAttribute("tb", "Thêm chi tiết hóa đơn thành công.");
                    } else {
                        session.setAttribute("tb", "Thêm chi tiết hóa đơn không thành công.");
                    }
                }
                response.sendRedirect("QuanLyChiTietHoaDon?idhoadon=" + idhoadon);
                return;
            }

            if("delete".equalsIgnoreCase(action) && macthd != null && !macthd.trim().isEmpty()) {
                Long ma = null;
                try {
                    ma = Long.valueOf(macthd);
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    session.setAttribute("tb", "Mã chi tiết hóa đơn không hợp lệ.");
                    response.sendRedirect("QuanLyChiTietHoaDon?idhoadon=" + idhoadon);
                    return;
                }
                int c = cbo.xoaChiTietHoaDon(ma);
                if (c > 0) {
                    session.setAttribute("tb", "Xóa thành công!");
                } else {
                    session.setAttribute("tb", "Xóa không thành công.");
                }
                response.sendRedirect("QuanLyChiTietHoaDon?idhoadon=" + idhoadon);
                return;
            }

            // Lấy thông tin hóa đơn
            ArrayList<HoaDon> hoaDonList = hbo.gethoadonbyid(idhoadon);
            if (hoaDonList != null && !hoaDonList.isEmpty()) {
                HoaDon hoaDon = hoaDonList.get(0); // Giả sử chỉ có một hóa đơn
                request.setAttribute("HoaDon", hoaDon);
            } else {
                session.setAttribute("tb", "Không tìm thấy hóa đơn.");
                response.sendRedirect("QuanLyHoaDon");
                return;
            }

            // Lấy danh sách chi tiết hóa đơn dựa trên idhoadon
            ArrayList<ChiTietHoaDon> dsct = cbo.getchitiethoadonbyidhoadon(idhoadon);
            request.setAttribute("dsct", dsct);

            // Thiết lập idhoadon cho JSP
            request.setAttribute("idhoadon", idhoadon);

            // Chuyển tiếp đến trang XemHoaDon.jsp
            RequestDispatcher rd = request.getRequestDispatcher("XemHoaDon.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            HttpSession session = request.getSession();
            session.setAttribute("tb", "Đã xảy ra lỗi. Vui lòng thử lại sau.");
            response.sendRedirect("QuanLyHoaDon");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
