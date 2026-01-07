<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Chi tiết sản phẩm</title>

<style>
.detail {
	width: 1000px;
	margin: 30px auto;
	display: flex;
	gap: 40px;
}

/* ảnh */
.img-slider {
	position: relative;
	width: 400px;
	height: 500px;
	overflow: hidden;
}

.slide {
	width: 100%;
	height: 100%;
	object-fit: cover;
	display: none;
}

.slide.active {
	display: block;
}

/* nút */
.btn {
	position: absolute;
	top: 50%;
	transform: translateY(-50%);
	background: rgba(0, 0, 0, 0.5);
	color: #fff;
	border: none;
	width: 36px;
	height: 36px;
	cursor: pointer;
	opacity: 0;
}

.prev {
	left: 10px;
}

.next {
	right: 10px;
}

.img-slider:hover .btn {
	opacity: 1;
}

/* info */
.infor h2 {
	margin: 0 0 10px;
}

.price {
	font-size: 20px;
	margin-bottom: 10px;
}

.actions {
	display: flex;
	gap: 10px;
	align-items: center;
}

.actions a, .actions button {
	display: inline-block;
	padding: 6px 10px;
	border: 1px solid #000;
	background: #fff;
	text-decoration: none;
	cursor: pointer;
}
</style>
</head>

<body>
	<jsp:include page="header.jsp" />

	<div class="detail">
		<c:if test="${product != null}">
			<div class="img-slider">
				<img class="slide active" src="${product.imageURL1}">
				<c:if test="${not empty product.imageURL2}">
					<img class="slide" src="${product.imageURL2}">
				</c:if>
				<c:if test="${not empty product.imageURL3}">
					<img class="slide" src="${product.imageURL3}">
				</c:if>

				<button class="btn prev" onclick="prevImg()">&#10094;</button>
				<button class="btn next" onclick="nextImg()">&#10095;</button>
			</div>

			<div class="infor">
				<h2>${product.name}</h2>
				<div class="price">Giá: ${product.price}đ</div>
				<p>Màu: ${product.color}</p>
				<p>Size: ${product.size}</p>
				<p>Loại: ${product.type}</p>

				<div class="actions">
					<a href="clientHome">Quay lại</a>

					<!-- ✅ POST add to cart -->
					<form action="cart" method="post" style="margin: 0;">
						<input type="hidden" name="action" value="add"> <input
							type="hidden" name="id" value="${product.id}">
						<button type="submit">Thêm vào giỏ</button>
					</form>
				</div>
			</div>
		</c:if>
	</div>

	<jsp:include page="footer.jsp" />

	<script>
		var index = 0;

		function showImg(i) {
			var slides = document.querySelectorAll(".slide");
			for (var j = 0; j < slides.length; j++)
				slides[j].classList.remove("active");
			slides[i].classList.add("active");
		}

		function nextImg() {
			var slides = document.querySelectorAll(".slide");
			index = index + 1;
			if (index >= slides.length)
				index = 0;
			showImg(index);
		}

		function prevImg() {
			var slides = document.querySelectorAll(".slide");
			index = index - 1;
			if (index < 0)
				index = slides.length - 1;
			showImg(index);
		}
	</script>

</body>
</html>
