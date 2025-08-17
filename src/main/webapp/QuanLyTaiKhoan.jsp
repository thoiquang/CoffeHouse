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
    max-width: 500px;
    border-radius: 50px; /* Round corners for search bar */
}

.form-inline .form-control {
    border-radius: 50px;
    padding: 20px;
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
        <!-- Navbar -->
        <nav class="navbar navbar-expand-lg navbar-light bg-light mb-4">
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
                                <span class="navbar-text mr-3">Xin chào: ${sessionScope.un}</span>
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
        <c:choose>
        	<c:when test="${sessionScope.un==null}">				
					<h3>Đăng nhập để xem mục này !</h3>				
			</c:when>
			<c:when test="${sessionScope.dn.getQuyen()==false}">				
					<h3>Tài khoản không đủ quyền để quản lý mục này !</h3>				
			</c:when>
			<c:otherwise>
				<!-- Container for Content -->
        <div class="container-fluid">
            <!-- Alert Messages -->
            <c:if test="${not empty sessionScope.tb}">
                <div class="alert alert-info alert-dismissible fade show" role="alert">
                    ${sessionScope.tb}
                    <button type="button" class="close" data-dismiss="alert" aria-label="Đóng">
                        <span aria-hidden="true">&times;</span>
                    </button>
                </div>
                <c:remove var="tb" scope="session"/>
            </c:if>

            <!-- Page Header -->
            <div class="d-flex justify-content-between align-items-center mb-4">
                <h2>Quản Lý Tài Khoản</h2>
                <!-- Button to Add Account -->
                <form method="post" action="QuanLyTaiKhoan?them" class="mb-0">
                    <input name="but1" type="submit" value="Thêm tài khoản" class="btn btn-success" style="border-radius: 20px">
                </form>
            </div>

            <!-- Accounts Table -->
            <div class="table-responsive">
                <table class="table table-striped table-hover align-items-center mb-0">
                    <thead class="thead-dark">
                        <tr>
                            <th>Tên đăng nhập</th>
                            <th>Mật khẩu</th>
                            <th>Quyền</th>
                            <th>Xóa</th>
                            <th>Cập nhật</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${danhsach}" var="l"> 
                            <tr>
                                <td>
                                    <div class="d-flex px-2 py-1">
                                        <div class="d-flex flex-column justify-content-center">
                                            <h6 class="mb-0 text-sm">${l.getTendangnhap()}</h6>
                                        </div>
                                    </div>
                                </td>
                                <td>
                                    <p class="text-xs font-weight-bold mb-0">***********</p>
                                </td>
                                <td class="align-middle text-center text-sm">
                                    <p class="text-xs font-weight-bold mb-0">${l.getQuyen()}</p>
                                </td>
                                <td> 
                                    <form action="XuLyTaiKhoan" method="post" onsubmit="return confirm('Bạn có chắc chắn muốn xóa ?');">
                                        <input id="msxoa" type="hidden" name="msxoa" value="${l.getTendangnhap()}">
                                        <button type="submit" class="btn btn-danger btn-sm"><i class="fas fa-trash-alt"></i> Xóa</button>
                                    </form>
                                </td>
                                <td>
                                    <a href="QuanLyTaiKhoan?tendn=${l.getTendangnhap()}&matkhau=${l.getMatkhau()}&quyen=${l.getQuyen()}" class="btn btn-warning btn-sm">
                                        <i class="fas fa-edit"></i> Cập nhật
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
			</c:otherwise>
        </c:choose>
        
    </main>

    <!-- Bootstrap JS, Popper.js, and jQuery -->
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js" integrity="sha384-DfXdWjp5rDJcC2k9A8nd4PPgD1yLvCqhLUIQuWRLjVvGpPpzXFWBZ3uh/NAYxUDe" crossorigin="anonymous"></script>
    <script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js" integrity="sha384-9/reFTGAW83EW2RD4QQUzJERgJEdv0ZkzYlTcQK0WZV1QzQzMlK/1wG40hgZBSG7" crossorigin="anonymous"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js" integrity="sha384-c0FYPqlqzQPtXQ/X1XlA43WH58qfNoVdGvNnE6XK3KUtwC/2d+yb/edBu3biK50+" crossorigin="anonymous"></script>
    
    <!-- JavaScript Tùy Chỉnh để Toggle Sidebar -->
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
