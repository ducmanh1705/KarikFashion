<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<style>

.grid-view{
    display: grid;
    grid-template-columns: repeat(4, 1fr);
    gap: 20px;
    margin: 30px;
}

.item{
    background: #87ceeb;
    padding: 10px;
    border-radius: 6px;
}

/* ảnh sản phẩm */
.product-img{
    width: 100%;
    height: 300px;
    object-fit: cover;  /* không méo */
    border-radius: 4px;
    
}

.name{
    margin-top: 8px;
    font-size: 18px;
}

.price{
    margin-top: 5px;
    font-size: 18px;
}


</style>
<body>
	<main>

		<div class="grid-view">
    <c:forEach var="product" items="${products}">
        <div class="item">
            <img src="${product.imageURL1}" alt="${product.name}" class="product-img">

            <div class="name"><b>${product.name}</b></div>
            <div class="price"><b>Giá: ${product.price}đ</b></div>
            <a href="clientHome?action=detail-product&id=${product.id}">
                Xem chi tiết
            </a>
        </div>
    </c:forEach>
</div>
		
	</main>
</body>
</html>