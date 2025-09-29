
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" type="text/css" rel="stylesheet">
    <script src="${pageContext.request.contextPath}/js/bootstrap.bundle.js" type="text/javascript"></script>
    <!-- Bootstrap Icons v1.5.0 -->
    <link href="${pageContext.request.contextPath}/css/bootstrap-icons.css" type="text/css" rel="stylesheet">
    <!-- Custom Styles -->
    <link href="${pageContext.request.contextPath}/css/styles.css" type="text/css" rel="stylesheet">

</head>
<header class="border-bottom shadow-sm">
    <div class="container-fluid py-2 d-flex justify-content-between align-items-center">
        <!-- Logo -->
        <div class="d-flex align-items-center">
            <a href="#"><span class="badge bg-primary me-2">Admin</span></a>
            <a href="#"> <strong>T3H Shop</strong> </a>
        </div>

        <!-- Client icon -->
        <div>
            <i class="bi bi-credit-card fs-4"></i>
            <span class="ms-1">Client</span>
        </div>
    </div>

    <!-- Menu dưới -->
    <nav class="navbar navbar-expand-lg navbar-light bg-white border-top">
        <div class="container-fluid">
            <!-- Menu trái -->
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                <li class="nav-item">
                    <a class="nav-link" href="#"><i class="bi bi-people"></i> Quản lý người dùng</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="#"><i class="bi bi-tags"></i> Quản lý thể loại</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="#"><i class="bi bi-journal"></i> Quản lý sản phẩm</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="#"><i class="bi bi-star"></i> Quản lý đánh giá</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="#"><i class="bi bi-receipt"></i> Quản lý đơn hàng</a>
                </li>
            </ul>

            <!-- Menu phải -->
            <div class="d-flex align-items-center">
                <span class="me-2">Xin chào <strong>T3H ADMIN</strong>!</span>
                <a href="" class="btn btn-outline-dark btn-sm"> Đăng xuất</a>
            </div>
        </div>
    </nav>
</header>
</html>
