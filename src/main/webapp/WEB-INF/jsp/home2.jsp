<%--
  Created by IntelliJ IDEA.
  User: minhduc
  Date: 26/9/25
  Time: 14:06
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Danh Sách Người Dùng</title>
    <jsp:include page="/WEB-INF/jsp/common/meta.jsp" />
</head>
<body>
<jsp:include page="/WEB-INF/jsp/common/header.jsp"></jsp:include>
<div class ="d-flex justify-content-between my-4 ">
    <h4>Quản lý Người Dùng</h4>
    <a href="">
        <button class="btn btn-primary">
            Thêm người dùng
        </button>
    </a>
</div>
<div class ="table">
    <th>#</th>
    <th>ID</th>
    <th>Tên Đăng Nhập</th>
    <th>Họ và tên</th>
    <th>Email</th>
    <th>Số điện thoại</th>
    <th>Giới tính</th>
    <th>Quyền</th>
    <th>Thao tác</th>
    <c:foreach var="user" items="%{}">
    <tr>

    </tr>
    </c:foreach>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp"></jsp:include>
</body>
</html>
