<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>
    <c:choose>
            <c:when test="${not empty hang}">Sửa Mặt Hàng</c:when>
            <c:otherwise>Thêm Mặt Hàng</c:otherwise>
        </c:choose>
    </title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <!-- Bootstrap 4 CSS -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <!-- Font Awesome 5 -->
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css" rel="stylesheet">
    
   <style>
        /* Sidebar styling */
        .fixed-left {
            position: fixed;
            top: 0;
            left: 0;
            height: 100%;
            width: 220px;
            overflow-x: hidden;
            overflow-y: auto;
            background-color: #343a40;
            padding-top: 20px;
            transition: width 0.3s;
            padding-left: 10px;
        }
        .fixed-left.collapsed {
            width: 60px;
        }
        main {
            margin-left: 220px;
            padding: 20px;
            transition: margin-left 0.3s;
        }
        main.collapsed {
            margin-left: 60px;
        }
        .sidenav-header img {
            display: block;
            margin: 0 auto;
            border-radius: 50%;
        }
        /* Adjustments for smaller screens */
        @media (max-width: 768px) {
            .fixed-left {
                width: 100%;
                height: auto;
                position: relative;
            }
            main {
                margin-left: 0;
            }
        }
        /* Tạo kiểu dáng cho form */
.form-horizontal {
    background-color: #f9f9f9;
    padding: 20px;
    border-radius: 8px;
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    max-width: 800px;
    margin: auto;
}

/* Tiêu đề form */
.form-horizontal .font-weight-bold {
    color: #333;
    font-size: 16px;
}

/* Các trường input */
.form-horizontal .form-control {
    border: 1px solid #ddd;
    border-radius: 4px;
    transition: border-color 0.3s ease, box-shadow 0.3s ease;
}

/* Hiệu ứng khi rê chuột và tập trung vào input */
.form-horizontal .form-control:focus {
    border-color: #007bff;
    box-shadow: 0 0 5px rgba(0, 123, 255, 0.5);
}

/* Nút lưu và quay lại */
.form-horizontal .btn {
    padding: 10px 20px;
    font-size: 16px;
    border-radius: 4px;
    transition: background-color 0.3s ease, transform 0.2s ease;
}

/* Hiệu ứng hover cho nút */
.form-horizontal .btn-primary:hover {
    background-color: #0056b3;
    transform: scale(1.05);
}

.form-horizontal .btn-secondary:hover {
    background-color: #6c757d;
    transform: scale(1.05);
}

/* Ảnh xem trước */
.form-horizontal .img-thumbnail {
    border-radius: 8px;
    border: 2px solid #ddd;
    max-height: 200px;
    margin-top: 10px;
}

/* Dòng input file */
.form-horizontal input[type="file"] {
    border: none;
    padding: 5px;
    background-color: #f0f0f0;
}

/* Khoảng cách giữa các hàng */
.form-horizontal .form-group {
    margin-bottom: 20px;
}

/* Select dropdown */
.form-horizontal select.form-control {
    background-color: #fff;
    cursor: pointer;
}

/* Hiệu ứng hover cho form */
.form-horizontal:hover {
    box-shadow: 0 6px 12px rgba(0, 0, 0, 0.15);
}
        
    </style>
   
</head>
<body>
    <!-- Sidebar -->
    <aside class="fixed-left bg-dark text-white" id="sidenav-main">
        <div class="sidenav-header text-center mb-4">
            <img src="img/anh1.jpg" width="100" class="img-fluid" alt="main_logo">
            <h5 class="mt-2">COFFE SÓC NÂU</h5>
        </div>
        <hr class="light mt-0 mb-2">
        <ul class="navbar-nav flex-column">
            <li class="nav-item">
                <a class="nav-link text-white" href="ThongKeMatHang">
                    <i class="fas fa-chart-line mr-2"></i>Trang chủ
                </a>
            </li>
            <li class="nav-item">
                <a class="nav-link text-white" href="QuanLyMatHang">
                    <i class="fas fa-clipboard-list mr-2"></i>Quản lý hàng
                </a>
            </li>
            <li class="nav-item">	
                <a class="nav-link text-white" href="QuanLyLoaiHang">
                    <i class="fas fa-table mr-2"></i>Quản lý loại
                </a>
            </li>
            <li class="nav-item">
                <a class="nav-link text-white" href="QuanLyTaiKhoan">
                    <i class="fas fa-user mr-2"></i>Quản lý tài khoản
                </a>
            </li>
            <li class="nav-item">
                <a class="nav-link text-white" href="QuanLyHoaDon">
                    <i class="fas fa-receipt mr-2"></i>Quản lý đơn hàng
                </a>
            </li>
            
        </ul>
    </aside>
<!-- Main Content -->
    <main>
        <nav class="navbar navbar-expand-lg navbar-light bg-light px-0 mx-4 shadow-none border-radius-xl" id="navbarBlur">
            <div class="container-fluid py-1 px-3">
                <!-- Nút dành cho màn hình nhỏ để mở rộng navbar -->
                <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarResponsive" aria-controls="navbarResponsive" aria-expanded="false" aria-label="Toggle navigation">
                    <span class="navbar-toggler-icon"></span>
                </button>

                <div class="collapse navbar-collapse mt-sm-0 mt-2 me-md-0 me-sm-4" id="navbarResponsive">
                    <!-- Ô tìm kiếm -->
                    <form class="form-inline ml-auto pe-md-3" action="QuanLyMatHang" method="post">
                        <div class="input-group">
                            <input type="text" name="key" placeholder="Từ khóa.." class="form-control">
                            <div class="input-group-append">
                                <button type="submit" class="btn btn-outline-secondary">
                                    <i class="fa fa-search"></i>
                                </button>
                            </div>
                        </div>
                    </form>

                    <!-- Các liên kết và thông tin người dùng -->
                    <ul class="navbar-nav justify-content-end">
                        <li class="nav-item d-flex align-items-center">
                            <c:choose>
                                <c:when test="${sessionScope.un!=null}">
                                    Hi: ${sessionScope.un} <a href="DangXuat" class="btn btn-outline-primary ml-2">
                                        <i class="fas fa-sign-out-alt"></i> Đăng xuất
                                    </a>
                                </c:when>
                                <c:otherwise>
                                    <a href="DangNhap" class="btn btn-outline-primary">
                                        <i class="fa fa-user mr-1"></i> Đăng nhập
                                    </a>
                                </c:otherwise>
                            </c:choose>
                        </li>
                        <!-- Nút sidenav cho màn hình nhỏ -->
                        <li class="nav-item d-xl-none ps-3 d-flex align-items-center">
                            <a href="javascript:;" class="nav-link text-body p-0" id="iconNavbarSidenav">
                                <span class="sidenav-toggler-inner">
                                    <i class="sidenav-toggler-line"></i>
                                    <i class="sidenav-toggler-line"></i>
                                    <i class="sidenav-toggler-line"></i>
                                </span>
                            </a>
                        </li>
                    </ul>
                </div>
            </div>
        </nav>
        
        <div class="container">
            <c:if test="${not empty sessionScope.tb}">
                <div class="alert alert-info alert-dismissible fade show" role="alert">
                    ${sessionScope.tb}
                    <button type="button" class="close" data-dismiss="alert" aria-label="Đóng">
                        <span aria-hidden="true">&times;</span>
                    </button>
                </div>
                <c:remove var="tb" scope="session"/>
            </c:if>

            <h2 class="mb-4">
				<div style="text-align: center; margin-bottom: 20px;">
				    <c:choose>
				        <c:when test="${not empty hang}">
				            <span style="color: green; font-weight: bold; font-size: 25px;">Sửa Mặt Hàng</span>
				        </c:when>
				        <c:otherwise>
				            <span style="color: green; font-weight: bold; font-size: 25px;">Thêm Mặt Hàng</span>
				        </c:otherwise>
				    </c:choose>
				</div>
			</h2>           	
            <!-- Bảng hiển thị danh sách mặt hàng -->
            <form action="XuLyMatHang" method="post" enctype="multipart/form-data" class="form-horizontal">
                    <input type="hidden" name="id" value="${not empty hang ? hang.idhang : ''}" />
                    
                   
                    <!-- Tên hàng -->
                    <div class="form-group row">
                        <label for="tensach" class="col-sm-2 col-form-label font-weight-bold">Tên Hàng:</label>
                        <div class="col-sm-10">
                            <input type="text" name="tenhang" id="tensach" class="form-control"
                                value="${not empty hang ? hang.tenhang : ''}" required />
                        </div>
                    </div>

                    <!-- Mô tả -->
                    <div class="form-group row">
                        <label for="mota" class="col-sm-2 col-form-label font-weight-bold">Mô tả:</label>
                        <div class="col-sm-10">
                            <input type="text" name="mota" id="mota" class="form-control"
                                value="${not empty hang ? hang.mota : ''}" required />
                        </div>
                    </div>

                    <!-- Số lượng -->
                    <div class="form-group row">
                        <label for="soluong" class="col-sm-2 col-form-label font-weight-bold">Số Lượng:</label>
                        <div class="col-sm-10">
                            <input type="number" name="soluong" id="soluong" class="form-control"
                                value="${not empty hang ? hang.soluong : ''}" required />
                        </div>
                    </div>

                    <!-- Giá -->
                    <div class="form-group row">
                        <label for="gia" class="col-sm-2 col-form-label font-weight-bold">Giá:</label>
                        <div class="col-sm-10">
                            <input type="number" name="gia" id="gia" class="form-control"
                                value="${not empty hang ? hang.gia : ''}" required />
                        </div>
                    </div>

                    <!-- Thể loại -->
                    <div class="form-group row">
                        <label for="maloai" class="col-sm-2 col-form-label font-weight-bold">Thể Loại:</label>
                        <div class="col-sm-10">
                            <select name="idloai" id="maloai" class="form-control" required>
                                 <c:forEach items="${dsloai}" var="loai">
				                    <option value="${loai.idloai}" <c:if test="${not empty hang && loai.idloai == hang.idloai}">selected</c:if>>${loai.tenloai}</option>
				                </c:forEach>
                            </select>
                        </div>
                    </div>

                    <!-- Ảnh -->
                    <div class="form-group row">
                        <label for="anh" class="col-sm-2 col-form-label font-weight-bold">Ảnh:</label>
                        <div class="col-sm-10">
                        	<input type="hidden" name="anhcu" value = "${hang.anh}">
                            <input type="file" name="upload" id="anh" class="form-control" accept="image/*" onchange="previewImage(event)" />
                            <br />
                            <img id="preview" src="${not empty hang ? hang.anh : ''}"
                                alt="Xem trước ảnh" class="img-thumbnail"
                                style="display: ${not empty hang ? 'block' : 'none'}; max-width: 200px;" />
                        </div>
                    </div>

                    <!-- Nút Lưu -->
                    <div class="form-group row">
                        <div class="col-sm-10 offset-sm-2">
                            <button type="submit" class="btn btn-primary">Lưu</button>
                            <a href="QuanLyMatHang" class="btn btn-secondary">Quay lại</a>
                        </div>
                    </div>
                </form>
            
        </div>
    </main>

    <!-- Thêm jQuery và Bootstrap JS -->
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.bundle.min.js"></script>
    
    <!-- JavaScript Tùy Chỉnh để Toggle Sidebar (Nếu Cần) -->
    <script>
        document.getElementById('iconNavbarSidenav').addEventListener('click', function () {
            $('#sidenav-collapse-main').collapse('toggle');
        });

        // Hàm xem trước ảnh
        function previewImage(event) {
            var reader = new FileReader();
            reader.onload = function(){
                var output = document.getElementById('preview');
                output.src = reader.result;
                output.style.display = 'block';
            };
            if(event.target.files[0]){
                reader.readAsDataURL(event.target.files[0]);
            }
        }
        function previewImage(event) {
            const reader = new FileReader();
            reader.onload = function () {
                const output = document.getElementById('preview');
                output.src = reader.result;
                output.style.display = 'block';
            };
            reader.readAsDataURL(event.target.files[0]);
        }

    </script>
</body>
</html>
