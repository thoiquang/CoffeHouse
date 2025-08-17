<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %> 
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %> 

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>
    <c:choose>
        <c:when test="${not empty dangnhapct}">Sửa Tài Khoản</c:when>
        <c:otherwise>Thêm Tài Khoản</c:otherwise>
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
    </style>
</head>
<body>
    <!-- Sidebar -->
    <aside class="fixed-left bg-dark text-white">
        <div class="sidenav-header text-center mb-4">
            <img src="img/anh1.jpg" width="100" class="img-fluid" alt="main_logo">
            <h5 class="mt-2">COFFE SÓC NÂU</h5>
        </div>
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
        <!-- Navbar -->
        <nav class="navbar navbar-expand-lg navbar-light bg-light mb-4">
            <button class="btn btn-outline-secondary d-lg-none" type="button" data-toggle="collapse" data-target="#navbarResponsive" aria-controls="navbarResponsive" aria-expanded="false" aria-label="Toggle navigation">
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
                                <a href="DangNhap" class="btn btn-outline-primary">
                                    <i class="fa fa-user mr-1"></i> Đăng nhập
                                </a>
                            </c:otherwise>
                        </c:choose>
                    </li>
                </ul>
            </div>
        </nav>
        
        <!-- Page Title -->
        <div class="container">
            <h2 class="mb-4">
                <c:choose>
                    <c:when test="${not empty dangnhapct}">Sửa Tài Khoản</c:when>
                    <c:otherwise>Thêm Tài Khoản</c:otherwise>
                </c:choose>
            </h2>
            
            <!-- Account Form Card -->
            <div style="border-radius: 30px" class="card">
                <div class="card-body">
                    <form method="post" action="XuLyTaiKhoan">
                        <!-- Tên Tài Khoản nếu tồn tại -->
						<c:if test="${not empty  dangnhapct.tendangnhap}">
						    <div class="form-group">
						        <label for="id">Tên Tài Khoản:</label>
						        <input type="text" id="id" name="id" readonly class="form-control" value="<c:out value="${dangnhapct.tendangnhap}" />">
						    </div>
						</c:if>
						
						<!-- Tên đăng nhập nếu không tồn tại tên tài khoản -->
						<c:if test="${empty dangnhapct.tendangnhap}">
						    <div class="form-group">
						        <label for="tendn">Tên đăng nhập:</label>
						        <input type="text" id="tendn" name="tendn" class="form-control" value="<c:out value="${dangnhapct != null ? dangnhapct.tendangnhap : ''}" />">
						    </div>
						</c:if>

                        
                        <!-- Mật khẩu -->
                        <div class="form-group">
                            <label for="matkhau">Mật khẩu:</label>
                            <input type="password" id="matkhau" name="matkhau" class="form-control" 
                            value="${not empty dangnhapct ? dangnhapct.getMatkhau() : ''}">
                        </div>
                        
                        <!-- Quyền -->
                        <div class="form-group">
                            <label for="quyen">Quyền:</label>
                            <input type="text" id="quyen" name="quyen" class="form-control" 
                            value="${not empty dangnhapct ? dangnhapct.getQuyen() : ''}">
                        </div>
                        
                        <!-- Buttons -->
                        <a href="QuanLyTaiKhoan" class="btn btn-danger">Trở lại</a>
                        <button type="submit" class="btn btn-success">Xác nhận</button>
                    </form>
                </div>
            </div>
        </div>
    </main>

    <!-- Bootstrap JS, Popper.js, and jQuery -->
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js" integrity="sha384-DfXdWjp5rDJcC2k9A8nd4PPgD1yLvCqhLUIQuWRLjVvGpPpzXFWBZ3uh/NAYxUDe" crossorigin="anonymous"></script>
    <script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js" integrity="sha384-9/reFTGAW83EW2RD4QQUzJERgJEdv0ZkzYlTcQK0WZV1QzQzMlK/1wG40hgZBSG7" crossorigin="anonymous"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js" integrity="sha384-c0FYPqlqzQPtXQ/X1XlA43WH58qfNoVdGvNnE6XK3KUtwC/2d+yb/edBu3biK50+" crossorigin="anonymous"></script>
    
    <!-- JavaScript Tùy Chỉnh để Toggle Sidebar (Nếu Cần) -->
    <script>
        $(document).ready(function(){
            $('#iconNavbarSidenav').on('click', function(){
                $('.fixed-left').toggleClass('active');
            });
        });
    </script>
</body>
</html>
