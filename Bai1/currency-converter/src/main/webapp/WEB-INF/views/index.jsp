<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Currency Converter</title>
</head>
<body>
<h2>Chuyển đổi USD sang VNĐ</h2>

<form action="convert" method="get">
    <label>Tỉ giá:</label>
    <input type="text" name="rate" placeholder="Nhập tỉ giá" required>
    <br><br>

    <label>Số USD:</label>
    <input type="text" name="usd" placeholder="Nhập USD" required>
    <br><br>

    <button type="submit">Chuyển đổi</button>
</form>

<c:if test="${vnd != null}">
    <h3>Kết quả:</h3>
    <p>Tỉ giá: ${rate}</p>
    <p>USD: ${usd}</p>
    <p>VNĐ: ${vnd}</p>
</c:if>

</body>
</html>