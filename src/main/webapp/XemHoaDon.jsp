<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %> 
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thông Tin Hóa Đơn</title>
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
       /* General Navbar Styles */
#navbarBlur {
    background-color: #f8f9fa !important; /* Light background */
    box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.1);
    border-radius: 10px; /* Smooth border radius */
}

.navbar-nav .nav-item .btn-outline-primary {
    font-weight: 500;
    border-radius: 30px; /* Rounded buttons */
    padding: 10px 15px; /* More padding for buttons */
    transition: all 0.3s ease;
}

.navbar-nav .nav-item .btn-outline-primary:hover {
    background-color: #007bff;
    color: #fff;
    border-color: #007bff;
}

/* Search Bar Styles */
.form-inline .input-group {
    width: 100%;
    max-width: 350px;
    border-radius: 50px; /* Round corners for search bar */
}

.form-inline .form-control {
    border-radius: 50px;
    padding: 10px;
}

.form-inline .input-group-append .btn-outline-secondary {
    border-radius: 50px;
    background-color: #007bff;
    color: #fff;
    transition: background-color 0.3s ease;
}

.form-inline .input-group-append .btn-outline-secondary:hover {
    background-color: #0056b3;
}

/* User Info & Login Button */
.navbar-nav .nav-item {
    margin-left: 15px;
}

.navbar-nav .nav-item a {
    font-weight: 500;
    font-size: 14px;
    color: #007bff;
    transition: color 0.3s ease;
}

.navbar-nav .nav-item a:hover {
    color: #0056b3;
}

.navbar-nav .nav-item c:when a {
    font-size: 16px;
    color: #333;
    font-weight: 600;
}

/* SideNav Button */
#iconNavbarSidenav {
    background-color: transparent;
    border: none;
    cursor: pointer;
}

#iconNavbarSidenav .sidenav-toggler-inner {
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    width: 20px;
    height: 15px;
}

#iconNavbarSidenav .sidenav-toggler-line {
    background-color: #333;
    height: 2px;
    width: 100%;
    border-radius: 5px;
}



<!--Body-->
/* General Styles */
body {
    font-family: 'Arial', sans-serif;
    background-color: #f8f9fa;
    color: #343a40;
}

.container {
    background-color: white;
    border-radius: 8px;
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    padding: 30px;
}

h2, h3 {
    color: #007bff;
    font-weight: 600;
}

h3.text-success {
    font-size: 1.5em;
    margin-top: 30px;
}

.alert-info {
    font-size: 1.1em;
    background-color: #d1ecf1;
    border-color: #bee5eb;
    color: #0c5460;
}

.alert-info .close {
    font-size: 1.5em;
}

.alert-warning {
    background-color: #fff3cd;
    color: #856404;
    border-color: #ffeeba;
    font-size: 1.1em;
}

/* Form Styling */
.form-horizontal {
    background-color: #f8f9fa;
    border-radius: 8px;
    padding: 20px;
}

.form-group label {
    font-weight: 600;
    color: #495057;
}

.form-control {
    border-radius: 5px;
    border: 1px solid #ced4da;
    box-shadow: none;
}

.form-control:focus {
    border-color: #007bff;
    box-shadow: 0 0 0 0.2rem rgba(0, 123, 255, 0.25);
}

button[type="submit"] {
    background-color: #28a745;
    color: white;
    border: none;
    padding: 10px 20px;
    border-radius: 5px;
    font-weight: 600;
    cursor: pointer;
}

button[type="submit"]:hover {
    background-color: #218838;
}

button.btn-secondary {
    background-color: #6c757d;
    color: white;
    border: none;
    padding: 10px 20px;
    border-radius: 5px;
}

button.btn-secondary:hover {
    background-color: #5a6268;
}

/* Modal */
.modal-content {
    border-radius: 8px;
    padding: 20px;
}

.modal-header {
    border-bottom: 2px solid #f1f1f1;
}

.modal-title {
    font-size: 1.3em;
    font-weight: 600;
    color: #007bff;
}

/* Table Styling */
.table {
    width: 100%;
    margin-top: 30px;
    border-collapse: collapse;
}

.table th, .table td {
    padding: 12px;
    text-align: center;
    vertical-align: middle;
}

.table th {
    background-color: #007bff;
    color: white;
}

.table td {
    background-color: #f8f9fa;
}

.table-bordered {
    border: 1px solid #dee2e6;
}

.table-striped tbody tr:nth-of-type(odd) {
    background-color: #f2f2f2;
}

.action-buttons {
    text-align: center;
}

.action-buttons a {
    padding: 6px 12px;
    margin: 0 5px;
    color: #fff;
    border-radius: 4px;
    text-decoration: none;
    font-weight: 600;
}

.action-buttons a.btn-danger {
    background-color: #dc3545;
}

.action-buttons a.btn-danger:hover {
    background-color: #c82333;
}

.action-buttons a.btn-primary {
    background-color: #007bff;
}

.action-buttons a.btn-primary:hover {
    background-color: #0056b3;
}

img {
    max-width: 100%;
    height: auto;
    border-radius: 5px;
}

/* Utility Classes */
.mb-3 {
    margin-bottom: 1rem;
}

.mt-3 {
    margin-top: 1rem;
}

.m-0 {
    margin: 0;
}

.text-center {
    text-align: center;
}

.font-weight-bold {
    font-weight: bold;
}

.text-primary {
    color: #007bff;
}

.text-success {
    color: #28a745;
}

/* Media Queries for Responsiveness */
@media (max-width: 768px) {
    .container {
        padding: 15px;
    }

    .form-horizontal {
        padding: 15px;
    }

    .table th, .table td {
        padding: 8px;
        font-size: 0.9em;
    }

    h2, h3 {
        font-size: 1.3em;
    }

    .action-buttons a {
        font-size: 0.9em;
        padding: 4px 8px;
    }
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

<!-- Button to toggle sidebar -->
<button class="toggle-btn" onclick="toggleSidebar()">☰</button>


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
        
 <div class="container my-5">
    <!-- Display session message if available -->
    <c:if test="${not empty sessionScope.tb}">
        <div class="alert alert-info alert-dismissible fade show" role="alert">
            ${sessionScope.tb}
            <button type="button" class="close" data-dismiss="alert" aria-label="Close">
                <span aria-hidden="true">&times;</span>
            </button>
        </div>
        <c:remove var="tb" scope="session"/>
    </c:if>

    <h2 class="mb-4 text-center text-primary">Thông Tin Hóa Đơn</h2>

    <!-- Invoice Information Form -->
    <form action="XuLyDonHang" method="post" enctype="multipart/form-data" class="form-horizontal shadow p-4 rounded bg-light">
        <input type="hidden" name="id" value="${not empty HoaDon ? HoaDon.IDhoadon : ''}" />

        <!-- Customer Name -->
        <div class="form-group row">
            <label for="tenkhachhang" class="col-sm-2 col-form-label font-weight-bold">Tên Khách Hàng:</label>
            <div class="col-sm-10">
                <input type="text" name="tenkhachhang" id="tenkhachhang" class="form-control" value="${not empty HoaDon ? HoaDon.tenkhachhang : ''}" readonly />
            </div>
        </div>

        <!-- Purchase Date -->
        <div class="form-group row">
            <label for="ngaymuaDisplay" class="col-sm-2 col-form-label font-weight-bold">Ngày mua:</label>
            <div class="col-sm-10">
                <input type="text" id="ngaymuaDisplay" class="form-control" 
                       value="<c:if test='${not empty HoaDon.ngaymua}'>
                               <fmt:formatDate value='${HoaDon.ngaymua}' pattern='yyyy-MM-dd HH:mm:ss'/>
                              </c:if>" readonly />
            </div>
        </div>

        <!-- Total Quantity -->
        <div class="form-group row">
            <label for="tongsoluong" class="col-sm-2 col-form-label font-weight-bold">Tổng Số Lượng:</label>
            <div class="col-sm-10">
                <input type="number" name="tongsoluong" id="tongsoluong" class="form-control" value="${not empty HoaDon ? HoaDon.tongsoluong : ''}" readonly />
            </div>
        </div>

        <!-- Total Price -->
        <div class="form-group row">
            <label for="gia" class="col-sm-2 col-form-label font-weight-bold">Tổng Giá:</label>
            <div class="col-sm-10">
                <input type="number" name="gia" id="gia" class="form-control" value="${not empty HoaDon ? HoaDon.tonggia : ''}" readonly />
            </div>
        </div>

        <!-- Total Amount -->
        <div class="form-group row">
            <label for="tongthanhtien" class="col-sm-2 col-form-label font-weight-bold">Tổng Thành Tiền:</label>
            <div class="col-sm-10">
                <input type="number" name="tongthanhtien" id="tongthanhtien" class="form-control" value="${not empty HoaDon ? HoaDon.thanhtien : ''}" readonly />
            </div>
        </div>

        <!-- Action Buttons -->
        <div class="form-group row">
            <div class="col-sm-10 offset-sm-2">
                <button type="submit" class="btn btn-success">Duyệt Hóa Đơn</button>
                <a href="QuanLyHoaDon" class="btn btn-secondary">Quay lại</a>
            </div>
        </div>
    </form>

    <!-- Invoice Details Table -->
    <c:if test="${not empty dsct}">
        <h3 class="mt-5 text-success">Chi Tiết Hóa Đơn</h3>

        <!-- Add Item Button -->
        <button type="button" class="btn btn-success mb-3" data-toggle="modal" data-target="#addChiTietHoaDonModal">
            Thêm Hàng Mới
        </button>

        <!-- Modal to Add Invoice Item -->
        <div class="modal fade" id="addChiTietHoaDonModal" tabindex="-1" role="dialog" aria-labelledby="addChiTietHoaDonModalLabel" aria-hidden="true">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <form action="QuanLyChiTietHoaDon" method="post">
                        <div class="modal-header">
                            <h5 class="modal-title" id="addChiTietHoaDonModalLabel">Thêm Chi Tiết Hóa Đơn</h5>
                            <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                <span aria-hidden="true">&times;</span>
                            </button>
                        </div>
                        <div class="modal-body">
                            <!-- Form Fields -->
                            <input type="hidden" name="action" value="add" />
                            <input type="hidden" name="idhoadon" value="${idhoadon}" />

                            <div class="form-group">
                                <label for="mamh">Mặt Hàng:</label>
                                <select class="form-control" id="mamh" name="tenhang" required>
                                    <c:forEach var="hang" items="${dshang}">
                                        <option value="${hang.tenhang}"<c:if test="${not empty hang && hang.tenhang == hang.tenhang}">selected</c:if>>${hang.tenhang}</option>
                                    </c:forEach>
                                </select>
                            </div>

                            <div class="form-group">
                                <label for="soluongmua">Số Lượng Mua:</label>
                                <input type="number" class="form-control" id="soluongmua" name="soluongmua" min="1" required />
                            </div>
                        </div>
                        <div class="modal-footer">
                            <button type="button" class="btn btn-secondary" data-dismiss="modal">Đóng</button>
                            <button type="submit" class="btn btn-primary">Thêm</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>

        <!-- Invoice Items Table -->
        <table class="table table-bordered table-striped">
            <thead class="thead-dark">
                <tr>
                    <th>Ảnh</th>
                    <th>Tên Hàng</th>
                    <th>Giá</th>
                    <th>Số Lượng Mua</th>
                    <th>Hành Động</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="cthd" items="${dsct}">
                    <tr>
                        <td>
                            <c:if test="${not empty cthd.anh}">
                                <img src="${cthd.anh}" alt="${cthd.tenhang}" width="50" />
                            </c:if>
                            <c:if test="${empty cthd.anh}">
                                Không có ảnh
                            </c:if>
                        </td>
                        <td>${cthd.tenhang}</td>
                        <td>${cthd.gia}</td>
                        <td>
                            <form action="QuanLyChiTietHoaDon" method="get" class="form-inline">
                                <input type="hidden" name="action" value="updateQuantity" />
                                <input type="hidden" name="macthd" value="${cthd.idchitiethoadon}" />
                                <input type="hidden" name="idhoadon" value="${idhoadon}" />
                                <input type="number" name="soluong" value="${cthd.soluongmua}" min="1" class="form-control form-control-sm mr-2" required />
                                <button type="submit" class="btn btn-sm btn-primary">Cập Nhật</button>
                            </form>
                        </td>
                        <td class="action-buttons">
                            <!-- Delete Button -->
                            <a href="QuanLyChiTietHoaDon?action=delete&macthd=${cthd.idchitiethoadon}&idhoadon=${idhoadon}"
                               class="btn btn-sm btn-danger" title="Xóa"
                               onclick="return confirm('Bạn có chắc chắn muốn xóa mục này?');">
                                <i class="fas fa-trash-alt"></i> Xóa
                            </a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>

    <!-- No Invoice Details Message -->
    <c:if test="${empty dsct}">
        <div class="alert alert-warning mt-3">Không có chi tiết hóa đơn nào để hiển thị.</div>
    </c:if>
</div>

    </main>

    <!-- Thêm jQuery và Bootstrap JS -->
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.bundle.min.js"></script>
    
    <!-- JavaScript Tùy Chỉnh để Toggle Sidebar và Hiển Thị Modal -->
    <script>
        document.getElementById('iconNavbarSidenav').addEventListener('click', function () {
            $('#sidenav-collapse-main').collapse('toggle');
        });

        // Nếu Controller đặt showAddModal=true, tự động mở modal khi trang tải
        <c:if test="${showAddModal}">
            $(document).ready(function(){
                $('#addChiTietHoaDonModal').modal('show');
            });
        </c:if>
    </script>
</body>
</html>
