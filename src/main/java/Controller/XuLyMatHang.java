package Controller;

import java.io.File;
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

import MatHangModal.MatHangBO;

/**
 * Servlet implementation class XuLyMatHang
 */
@WebServlet("/XuLyMatHang")
public class XuLyMatHang extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public XuLyMatHang() {
        super();
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        response.setCharacterEncoding("utf-8");
        HttpSession session = request.getSession();
        String msxoa = request.getParameter("msxoa");
        MatHangBO sbo = new MatHangBO();
        
        if(msxoa != null) {
            try {
                Long xoa = Long.valueOf(msxoa);
                int del = sbo.xoaHang(xoa);
                if(del > 0) {
                    session.setAttribute("tb", "Xóa thành công!");
                } else {
                    session.setAttribute("tb", "Xóa không thành công");
                }
                response.sendRedirect("QuanLyMatHang");
            }  catch (Exception e) {
                e.printStackTrace();
                session.setAttribute("tb", "Đã xảy ra lỗi khi xóa hàng.");
                response.sendRedirect("QuanLyMatHang");
            }
        } else {
            // Xử lý thêm hoặc cập nhật hàng hóa
            String idhang = null, idloai = null, tenhang = null, mota = null, gia = null, anh = null;
            String soluong = null, anhupload = null,anhcu=null;
            int kt = 0;
            
            DiskFileItemFactory fileItemFactory = new DiskFileItemFactory();
            ServletFileUpload upload = new ServletFileUpload(fileItemFactory);
            try {
                List<FileItem> fileItems = upload.parseRequest(request);
                for(FileItem fileItem : fileItems) {
                    if(!fileItem.isFormField()) {
                        String nameImg = fileItem.getName();
                        if(nameImg != null && !nameImg.trim().isEmpty()) {
                            String dirUrl = request.getServletContext().getRealPath("") + File.separator + "img";
                            File dir = new File(dirUrl);
                            if(!dir.exists()) {
                                dir.mkdir();
                            }
                            String fileImg = dirUrl + File.separator + nameImg;
                            File file = new File(fileImg);
                            try {
                                fileItem.write(file);
                                anhupload = "img/" + nameImg;
                            } catch (Exception e) {
                                e.printStackTrace();
                                session.setAttribute("tb", "Đã xảy ra lỗi khi tải lên ảnh.");
                                response.sendRedirect("QuanLyMatHang");
                                return;
                            }
                        }
                    } else {
                        String tentk = fileItem.getFieldName();
                        String value = fileItem.getString("UTF-8").trim();
                        switch(tentk) {
                            case "id":
                                if(!value.isEmpty()) {
                                    idhang = value;
                                    kt = 1;
                                }
                                break;
                            case "idhang":
                                idhang = value;
                                break;
                            case "idloai":
                                idloai = value;
                                break;
                            case "tenhang":
                                tenhang = value;
                                break;
                            case "mota":
                                mota = value;
                                break;
                            case "gia":
                                gia = value;
                                break;
                            case "soluong":
                                soluong = value;
                                break;
                            case "anhcu":
                            	anhcu = value;
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                session.setAttribute("tb", "Đã xảy ra lỗi khi xử lý dữ liệu.");
                response.sendRedirect("QuanLyMatHang");
                return;
            }
            
            // Kiểm tra và chuyển đổi các giá trị
            try {
                Long IDhang = null;
                if(idhang != null && !idhang.isEmpty()) {
                    IDhang = Long.valueOf(idhang);
                }
                
                if(kt == 0) {
                    // Thêm hàng
                    if(soluong == null || soluong.isEmpty() || gia == null || gia.isEmpty()) {
                        session.setAttribute("tb", "Thông tin cần điền trống.");
                        response.sendRedirect("QuanLyMatHang");
                        return;
                    } else {
                        Long IDloai = null, g = null, sl = null;
                        try {
                            IDloai = Long.valueOf(idloai);
                            g = Long.valueOf(gia);
                            sl = Long.valueOf(soluong);
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                            session.setAttribute("tb", "Giá hoặc số lượng không hợp lệ.");
                            response.sendRedirect("QuanLyMatHang");
                            return;
                        }
                        int c = sbo.insertHang(IDloai, tenhang, mota, g, anhupload, sl);
                        if(c > 0) {
                            session.setAttribute("tb", "Thêm hàng thành công.");
                        } else {
                            session.setAttribute("tb", "Thêm hàng không thành công.");
                        }
                        response.sendRedirect("QuanLyMatHang");		
                    }
                } else {
                    // Cập nhật hàng
                    if(soluong == null || soluong.isEmpty() || gia == null || gia.isEmpty()) {
                        session.setAttribute("tb", "Thông tin cần điền trống.");
                        response.sendRedirect("QuanLyMatHang");
                        return;
                    } else {
                        Long IDloai = null, g = null, sl = null;
                        try {
                            IDloai = Long.valueOf(idloai);
                            g = Long.valueOf(gia);
                            sl = Long.valueOf(soluong);
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                            session.setAttribute("tb", "Giá hoặc số lượng không hợp lệ.");
                            response.sendRedirect("QuanLyMatHang");
                            return;
                        }
                        if(anhupload==null || anhupload.isEmpty()) {
                        	anhupload=anhcu;
                        }
                        int c = sbo.updateHang(IDhang, IDloai, tenhang, mota, g, anhupload, sl);
                        if(c > 0) {
                            session.setAttribute("tb", "Cập nhật thành công.");
                        } else {
                            session.setAttribute("tb", "Cập nhật không thành công.");
                        }
                        response.sendRedirect("QuanLyMatHang");
                    }
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
                session.setAttribute("tb", "ID hàng không hợp lệ.");
                response.sendRedirect("QuanLyMatHang");
            } catch (Exception e) {
                e.printStackTrace();
                session.setAttribute("tb", "Đã xảy ra lỗi khi xử lý dữ liệu.");
                response.sendRedirect("QuanLyMatHang");
            }
        }
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

}
