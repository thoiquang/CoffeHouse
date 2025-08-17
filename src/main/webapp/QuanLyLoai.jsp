<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %> 

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="utf-8">
    <title>Quản Lý Loại Hàng</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <!-- Bootstrap 4 CSS -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <!-- Font Awesome 5 -->
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css" rel="stylesheet">
    
    <style>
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
        /* Tổng thể cho bảng */
.table {
    font-family: 'Arial', sans-serif;
    border-collapse: collapse;
    margin: 20px 0;
    width: 100%;
    box-shadow: 0 5px 10px rgba(0, 0, 0, 0.15);
}

.table thead {
    background-color: #343a40;
    color: #fff;
    text-align: center;
    font-weight: bold;
}

.table th, 
.table td {
    padding: 12px 15px;
    text-align: center;
    border: 1px solid #ddd;
}

.table tbody tr {
    transition: background-color 0.3s ease;
}

.table tbody tr:nth-child(odd) {
    background-color: #f9f9f9;
}

.table tbody tr:nth-child(even) {
    background-color: #f4f4f4;
}

.table tbody tr:hover {
    background-color: #e2e6ea;
}

/* Cột Tên Loại Hàng */
.ten-loai-hang {
    font-weight: bold;
    text-align: left;
    color: #333;
}

/* Hành động (Nút Sửa và Xóa) */
.action-buttons {
    display: flex;
    justify-content: center;
    gap: 10px;
}

.action-buttons .btn {
    display: inline-flex;
    align-items: center;
    justify-content: center;
    width: 35px;
    height: 35px;
    padding: 0;
    font-size: 14px;
    transition: transform 0.2s ease, box-shadow 0.2s ease;
}

.action-buttons .btn:hover {
    transform: scale(1.1);
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
}

.action-buttons .btn-sm {
    border-radius: 50%;
}

/* Nút Xóa */
.action-buttons .btn-danger {
    background-color: #dc3545;
    border: none;
    color: white;
}

.action-buttons .btn-danger:hover {
    background-color: #c82333;
}

/* Nút Sửa */
.action-buttons .btn-warning {
    background-color: #ffc107;
    border: none;
    color: white;
}

.action-buttons .btn-warning:hover {
    background-color: #e0a800;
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
                                    Xin chào: ${sessionScope.un} <a href="DangXuat" class="btn btn-outline-primary ml-2">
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
        <c:choose>
        	<c:when test="${sessionScope.un==null}">				
					<h3>Đăng nhập để xem mục này !</h3>				
			</c:when>
			<c:when test="${sessionScope.dn.getQuyen()==false}">				
					<h3>Tài khoản không đủ quyền để quản lý mục này !</h3>				
			</c:when>
			<c:otherwise>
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

            <h2 class="mb-4">Quản Lý Loại Hàng</h2>

            <!-- Form tìm kiếm -->
            <form action="QuanLyLoaiHang" method="get" class="form-inline mb-3">
               
                <a href="QuanLyLoaiHang?them" class="btn btn-success ml-2" style="border-radius: 20px">Thêm Loại Hàng Mới</a>
            </form>

            <!-- Bảng hiển thị danh sách mặt hàng -->
            <c:if test="${not empty ds}">
                <table class="table table-bordered table-striped">
                    <thead class="thead-dark">
                        <tr>
                            <th>Mã Loại Hàng</th>
                            <th class="ten-loai-hang">Tên Loại Hàng</th>
                            
                            <th>Hành Động</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="loai" items="${ds}">
                            <tr>
                                <td>${loai.idloai}</td>
                                <td class="ten-loai-hang">${loai.tenloai}</td>                                                           
                                <td class="action-buttons">
                                    <!-- Nút Xóa (Icon Trash) -->
                                    <form action="XuLyLoaiHang" method="get" onsubmit="return confirm('Bạn có chắc chắn muốn xóa loại hàng này?');">
                                        <input type="hidden" name="msxoa" value="${loai.idloai}">
                                        <button type="submit" class="btn btn-danger btn-sm" title="Xóa">
                                            <i class="fas fa-trash"></i>
                                        </button>
                                    </form>
                                    <!-- Nút Sửa (Icon Edit) -->
                                    <a href="QuanLyLoaiHang?idloai=${loai.idloai}&tenloai=${loai.tenloai}" class="btn btn-warning btn-sm" title="Sửa">
                                        <i class="fas fa-edit"></i>
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:if>
        </div>
			</c:otherwise>
        </c:choose>
        
    </main>

    <!-- Thêm jQuery và Bootstrap JS -->
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.bundle.min.js"></script>
    
    <!-- JavaScript Tùy Chỉnh để Toggle Sidebar (Nếu Cần) -->
    <script>
        document.getElementById('iconNavbarSidenav').addEventListener('click', function () {
            $('#sidenav-collapse-main').collapse('toggle');
        });
    </script>
</body>
</html>
