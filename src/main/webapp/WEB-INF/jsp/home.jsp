<%--
  Created by IntelliJ IDEA.
  User: minhd
  Date: 25/09/2025
  Time: 4:55 CH
  To change this template use File | Settings | File Templates.
--%><%@ page isELIgnored="false" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title> Trang chủ</title>
    <jsp:include page="/WEB-INF/jsp/common/meta.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/jsp/common/header.jsp"></jsp:include>

<div class="container my-4">
    <div class="card p-4 shadow-sm">
        <h3 class="mb-4">Quản lý Shop Bán Sách</h3>
        <div class="row text-center">
            <!-- Người dùng -->
            <div class="col-md-3 mb-3">
                <div class="card shadow-sm">
                    <div class="card-body">
                        <h4 class="fw-bold">${soluong1}</h4>
                        <p class="text-muted mb-0">người dùng</p>
                    </div>
                </div>
            </div>
            <!-- Thể loại sách -->
            <div class="col-md-3 mb-3">
                <div class="card shadow-sm">
                    <div class="card-body">
                        <h4 class="fw-bold">${soluong3}</h4>
                        <p class="text-muted mb-0">thể loại sách</p>
                    </div>
                </div>
            </div>
            <!-- Sách -->
            <div class="col-md-3 mb-3">
                <div class="card shadow-sm">
                    <div class="card-body">
                        <h4 class="fw-bold">${soluong2}</h4>
                        <p class="text-muted mb-0">sách</p>
                    </div>
                </div>
            </div>
            <!-- Đơn hàng -->
            <div class="col-md-3 mb-3">
                <div class="card shadow-sm">
                    <div class="card-body">
                        <h4 class="fw-bold">${soluong4}</h4>
                        <p class="text-muted mb-0">đơn hàng</p>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>
<jsp:include page="/WEB-INF/jsp/common/footer.jsp"></jsp:include>

</body>
</html>
