<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>
    <c:choose>
            <c:when test="${not empty loai}">Sửa Loại Hàng</c:when>
            <c:otherwise>Thêm Loại Hàng</c:otherwise>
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
		        /* Tổng thể container */
		.container {
		    max-width: 800px;
		    margin: 30px auto;
		    padding: 20px;
		    background-color: #ffffff;
		    border-radius: 10px;
		    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
		}
		
		/* Tiêu đề */
		h2 {
		    font-size: 28px;
		    font-weight: bold;
		    color: #333;
		    margin-bottom: 20px;
		    text-align: center;
		}
		
		/* Alert thông báo */
		.alert {
		    font-size: 16px;
		    padding: 15px;
		    border-radius: 5px;
		    box-shadow: 0 2px 6px rgba(0, 0, 0, 0.1);
		}
		
		.alert-info {
		    background-color: #d9edf7;
		    color: #31708f;
		    border-color: #bce8f1;
		}
		
		.alert .close {
		    font-size: 20px;
		    color: #555;
		    opacity: 0.7;
		    transition: opacity 0.3s;
		}
		
		.alert .close:hover {
		    opacity: 1;
		}
		
		/* Form */
		.form-horizontal {
		    font-family: 'Arial', sans-serif;
		}
		
		/* Label */
		.form-group label {
		    font-size: 16px;
		    font-weight: bold;
		    color: #555;
		    margin-bottom: 5px;
		}
		
		/* Input */
		.form-group .form-control {
		    font-size: 16px;
		    padding: 10px;
		    border-radius: 5px;
		    border: 1px solid #ddd;
		    transition: border-color 0.3s, box-shadow 0.7s;
		}
		
		.form-group .form-control:focus {
		    border-color: #007bff;
		    box-shadow: 0 0 8px rgba(0, 123, 255, 0.3);
		}
		
		/* Nút bấm */
		.btn {
		    font-size: 16px;
		    padding: 10px 20px;
		    border-radius: 5px;
		    transition: background-color 0.3s, transform 0.2s;
		}
		
		/* Nút Lưu */
		.btn-primary {
		    background-color: #green;
		    border: none;
		    color: white;
		}
		
		.btn-primary:hover {
		    background-color: #0056b3;
		    transform: scale(1.05);
		}
		
		/* Nút Quay lại */
		.btn-secondary {
		    background-color: #6c757d;
		    border: none;
		    color: white;
		}
		
		.btn-secondary:hover {
		    background-color: #5a6268;
		    transform: scale(1.05);
		}
		
		/* Khoảng cách giữa các nút */
		.form-group .btn + .btn {
		    margin-left: 10px;
		}
		
		/* Hiệu chỉnh hàng ngang */
		.form-group.row {
		    margin-bottom: 20px;
		}
		
		/* Form group tổng thể */
		.form-group {
		    display: flex;
		    flex-wrap: wrap;
		    align-items: center;
		    margin-bottom: 15px;
		}
		
		/* Form label cột */
		.form-group label {
		    text-align: right;
		    margin-right: 10px;
		}
		
		/* Căn chỉnh các nút */
		.form-group .offset-sm-2 {
		    margin-left: calc(16.6667% + 10px);
		}
		
		/* Responsive */
		@media (max-width: 768px) {
		    .form-group label {
		        text-align: left;
		        margin-bottom: 5px;
		    }
		
		    .form-group .offset-sm-2 {
		        margin-left: 0;
		    }
		}
		.text-green {
	    color: green;
	    font-weight: bold; /* Tùy chỉnh thêm */
	    font-size: 30px; /* Tùy chỉnh cỡ chữ */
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
				<c:choose>
				    <c:when test="${not empty loai}">
				        <span class="text-green">Sửa Loại Hàng</span>
				    </c:when>
				    <c:otherwise>
				        <span class="text-green">Thêm Loại Hàng</span>
				    </c:otherwise>
				</c:choose>
			</h2>           
            <!-- Bảng hiển thị danh sách mặt hàng -->
            <form action="XuLyLoaiHang" method="post" enctype="multipart/form-data" class="form-horizontal">
                    <input type="hidden" name="id" value="${not empty loai ? loai.idloai : ''}" />
                    
                   
                    <!-- Tên hàng -->
                    <div class="form-group row">
                        <label for="tensach" class="col-sm-2 col-form-label font-weight-bold">Tên Loại:</label>
                        <div class="col-sm-10">
                            <input type="text" name="tenloai" id="tensach" class="form-control"
                                value="${not empty loai ? loai.tenloai : ''}" required />
                        </div>
                    </div>                 
                    <!-- Nút Lưu -->
                    <div class="form-group row">
                        <div class="col-sm-10 offset-sm-2">
                            <button type="submit" class="btn btn-primary">Lưu</button>
                            <a href="QuanLyLoaiHang" class="btn btn-secondary">Quay lại</a>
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
    </script>
</body>
</html>
