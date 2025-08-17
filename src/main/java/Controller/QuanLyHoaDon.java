<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản Lý Tài Khoản</title>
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
        /* Custom CSS for the Login Modal */
        .modal-dialog {
            max-width: 400px;
            margin: 30px auto;
        }
        .modal-content {
            border-radius: 10px;
            border: none;
            padding: 20px;
            background-color: #f8f9fa;
        }
        .modal-header {
            border-bottom: none;
            text-align: center;
        }
        .modal-title {
            font-size: 24px;
            font-weight: bold;
            color: #495057;
        }
        .form-group {
            margin-bottom: 15px;
        }
        .form-group label {
            font-weight: bold;
            color: #495057;
        }
        .form-control {
            height: 45px;
            border-radius: 5px;
            border: 1px solid #ced4da;
        }
        .form-control:focus {
            border-color: #007bff;
            box-shadow: 0 0 0 0.2rem rgba(0, 123, 255, 0.25);
        }
        .invalid-feedback {
            font-size: 0.9rem;
            color: #dc3545;
        }
        .btn-primary {
            width: 100%;
            padding: 12px;
            background-color: #007bff;
            border: none;
            border-radius: 5px;
            font-size: 16px;
        }
        .btn-primary:hover {
            background-color: #0056b3;
        }
        .alert-danger {
            background-color: #f8d7da;
            border-color: #f5c6cb;
            color: #721c24;
            font-size: 0.9rem;
            margin-top: 10px;
            text-align: center;
        }
        /* For responsive design */
        @media (max-width: 768px) {
            .modal-dialog {
                margin: 15px;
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
        .navbar-nav .nav-item .navbar-text {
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
                    <i class="fas fa-chart-line mr-2"></i> Trang chủ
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
        <!-- Navbar -->
        <nav class="navbar navbar-expand-lg navbar-light bg-light mb-4">
            <!-- Sidebar Toggle Button -->
            <button id="iconNavbarSidenav" class="btn btn-outline-secondary mr-2" type="button">
                <div class="sidenav-toggler-inner">
                    <div class="sidenav-toggler-line"></div>
                    <div class="sidenav-toggler-line"></div>
                    <div class="sidenav-toggler-line"></div>
                </div>
            </button>

            <button class="btn btn-outline-secondary d-lg-none mr-2" type="button" data-toggle="collapse" data-target="#navbarResponsive" aria-controls="navbarResponsive" aria-expanded="false" aria-label="Toggle navigation">
                <i class="fas fa-bars"></i>
            </button>

            <div class="collapse navbar-collapse" id="navbarResponsive">
                <!-- Search Form -->
                <form class="form-inline ml-auto mb-2 mb-lg-0" action="QuanLyMatHang" method="post">
                    <div class="input-group">
                        <input type="text" name="key" placeholder="Từ khóa..." class="form-control">
                        <div class="input-group-append">
                            <button type="submit" class="btn btn-outline-secondary">
                                <i class="fa fa-search"></i>
                            </button>
                        </div>
                    </div>
                </form>

                <!-- User Links -->
                <ul class="navbar-nav ml-3">
                    <li class="nav-item">
                        <c:choose>
                            <c:when test="${sessionScope.un != null}">
                                <span class="navbar-text mr-3">Hi: ${sessionScope.un}</span>
                                <a href="DangXuat" class="btn btn-outline-primary">
                                    <i class="fas fa-sign-out-alt"></i> Đăng xuất
                                </a>
                            </c:when>
                            <c:otherwise>
                                <a class="btn btn-outline-primary" data-toggle="modal" data-target="#loginModal">
                                    <i class="fa fa-user mr-1"></i> Đăng nhập
                                </a>
                            </c:otherwise>
                        </c:choose>
                    </li>
                </ul>
            </div>
        </nav>

        <!-- Container for Content -->
        <div class="container-fluid">
            <!-- Login Modal -->
            <div class="modal fade" id="loginModal" tabindex="-1" role="dialog" aria-labelledby="loginModalLabel" aria-hidden="true">
                <div class="modal-dialog modal-sm" role="document">
                    <div class="modal-content">
                        <div class="modal-header">
                            <h4 class="modal-title" id="loginModalLabel">Đăng nhập</h4>
                            <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                                <span aria-hidden="true">&times;</span>
                            </button>
                        </div>
                        <div class="modal-body">
                            <form method="post" action="DangNhap" class="needs-validation" novalidate>
                                <div class="form-group">
                                    <label for="txtun"><b>Tên đăng nhập:</b></label>
                                    <input type="text" class="form-control" id="txtun" name="txtun" placeholder="Tên đăng nhập" required>
                                    <div class="invalid-feedback">
                                        Vui lòng nhập tên đăng nhập.
                                    </div>
                                </div>
                                <div class="form-group">
                                    <label for="txtpass"><b>Mật khẩu:</b></label>
                                    <input type="password" class="form-control" id="txtpass" name="txtpass" placeholder="Mật khẩu" required>
                                    <div class="invalid-feedback">
                                        Vui lòng nhập mật khẩu.
                                    </div>
                                </div>
                                <button type="submit" class="btn btn-primary">Đăng nhập</button>
                                <c:if test="${not empty tb}">
                                    <div class="alert alert-danger mt-3">
                                        <c:out value="${tb}" />
                                    </div>
                                </c:if>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </main>

    <!-- jQuery (full version), Popper.js, and Bootstrap JS -->
    <script src="https://code.jquery.com/jquery-3.5.1.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>

    <!-- JavaScript để Toggle Sidebar -->
    <script>
        $(document).ready(function(){
            $('#iconNavbarSidenav').on('click', function(){
                $('#sidenav-main').toggleClass('collapsed');
                $('main').toggleClass('collapsed');
            });
        });
    </script>
</body>
</html>