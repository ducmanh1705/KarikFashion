<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Trang chủ</title>
</head>
<style>
header {
	display: flex;
	background-color: white;
	text-align: center;
	align-items: center;
	padding: 15px;
}

.logo {
	flex: 2;
}

.menu {
	flex: 4;
	display: flex;
	gap: 70px;
}

.menu a {
	text-decoration: none;
	color: black;
	transition: transform 0.2s ease;
}

.menu a:hover {
	transform: scale(1.1);
}

.dropdown {
	position: relative;
}

/* Menu con (ẩn mặc định) */
.dropdown-content {
	display: none;
	position: absolute;
	background-color: white;
	border: 1px solid #ddd;
	padding: 10px;
	min-width: 150px;
	border-radius: 10px;
}

.dropdown a {
	display: block;
	text-align: left;
	margin-bottom: 10px;
	transition: 0.2s;
}

.dropdown:hover .dropdown-content {
	display: block;
}

.dropdown-content a {
	display: block;
	text-align: left;
	margin-bottom: 10px;
	transition: transform 0.2s ease;
}

.dropdown-content a:hover {
	transform: scale(1.05);
}

.others {
	flex: 4;
	display: flex;
	gap: 20px;
	justify-content: flex-end;
}

main {
	text-align: left;
}

main a {
	text-decoration: none;
	border: 1px solid #ddd;
	background: #fafafa;
	padding: 10px;
	color: black;
}

.grid-view {
	display: grid;
	grid-template-columns: repeat(4, 1fr); /* 4 cột tự co giãn */
	gap: 20px; /* khoảng cách giữa sản phẩm */
}

.item {
	text-align: center;
	background: #fafafa;
}

.item img {
	width: 100%;
}

.item .name {
	margin-top: 5px;
}

.item .price {
	margin-top: 5px;
}

footer {
	display: flex;
	background-color: #ADD8E6;
}

.aboutme {
	margin-right: 100px;
}

.contact a {
	margin-right: 20px;
}
</style>
<body>
	<header>
		<div class="logo">
			<a href="clientHome"><img
				src="https://pos.nvncdn.com/fa2431-2286/store/20250401_f1NOcGbX.png?v=1743478505 "
				alt="Ảnh logo" width="100"></a>
		</div>

		<div class="menu">
			<div class="dropdown">
				<a href="clientHome?action=filterSearch&type=mens"><b>ÁO NAM</b></a>
				<div class="dropdown-content">
					<a href="clientHome?action=filterSearch&type=menstshirt">Áo
						Phông</a> <a href="clientHome?action=filterSearch&type=menstpolo">Áo
						Polo</a> <a href="clientHome?action=filterSearch&type=menssweater">Áo
						Len</a> <a href="clientHome?action=filterSearch&type=mensjacket">Áo
						Khoác</a> <a href="clientHome?action=filterSearch&type=menssweatshirt">Áo
						Nỉ</a> <a href="clientHome?action=filterSearch&type=menshoodie">Áo
						Hooide</a> <a href="clientHome?action=filterSearch&type=mensblazer">Áo
						Blazer</a>
				</div>
			</div>
			<div class="dropdown">
				<a href="clientHome?action=filterSearch&type=menspant"><b>QUẦN
						NAM</b></a>
				<div class="dropdown-content">
					<a href="clientHome?action=filterSearch&type=mensjean">Quần
						Jeans</a> <a href="clientHome?action=filterSearch&type=menstrouser">Quần
						Âu</a> <a href="clientHome?action=filterSearch&type=mensjogger">Quần
						Jogger</a> <a href="clientHome?action=filterSearch&type=menskaki">Quần
						Kaki</a>
				</div>
			</div>
			<div class="dropdown">
				<a href="clientHome?action=filterSearch&type=mensaccessory"><b>PHỤ
						KIỆN</b></a>
				<div class="dropdown-content">
					<a href="clientHome?action=filterSearch&type=mensbelt">Dây Lưng</a>
					<a href="clientHome?action=filterSearch&type=mensbag">Ba Lô +
						Cặp Sách</a> <a href="clientHome?action=filterSearch&type=underwear">Quần
						Lót</a>
				</div>
			</div>

		</div>

		<div class="others">
			<form id="searchForm" action="clientHome" method="get">
				<input type="hidden" name="action" value="search"> <input
					type="text" name="name" id="searchInput" placeholder="Tìm kiếm"
					style="border-radius: 10px;">

				<button type="submit" style="background: none; border: none;">
					<img alt="search"
						src="https://cdn-icons-png.flaticon.com/128/54/54481.png"
						width="20">
				</button>
			</form>
			<c:choose>
				<c:when test="${sessionScope.user != null}">
					<a href="infor.jsp"> <img alt="Ảnh hình nhân"
						src="https://cdn-icons-png.flaticon.com/128/1077/1077063.png"
						width="20">
					</a>
				</c:when>
				<c:otherwise>
					<a href="login.jsp"> <img alt="Ảnh hình nhân"
						src="https://cdn-icons-png.flaticon.com/128/1077/1077063.png"
						width="20">
					</a>
				</c:otherwise>
			</c:choose>

			<a href="#"><img alt="Ảnh trái tim"
				src="https://cdn-icons-png.flaticon.com/128/1077/1077035.png"
				width="20"></a> <a href="#"><img alt="Ảnh giỏ hàng"
				src="https://cdn-icons-png.flaticon.com/128/1170/1170678.png"
				width="20"></a>
		</div>
	</header>

	<main>

		<h3>Trang chủ > ${label}</h3>
		<div class="grid-view">
			<c:forEach var="product" items="${product}">
				<div class="item">
					<img src="${product.imageURL}" alt="${product.name }">
					<div class="name" style="font-size: 20px">
						<b>${product.name}</b>
					</div>
					<div class="price" style="font-size: 22px">
						<b>${product.price }đ</b>
					</div>
				</div>

			</c:forEach>
		</div>
	</main>

	<footer>
		<div class="aboutme">
			<h3>Về nhóm tác giả</h3>
			<p>Nhóm Web 10 VNUA</p>
			<p>Các thành viên:</p>
			<p>-Nguyễn Xuân Lộc - 687699</p>
			<p>-Lương Đức Mạnh - 687713</p>
			<p>-Đặng Phương Nam - 687731</p>
			<p>-Nguyễn Ngọc Trà My -</p>
			<p>....</p>
		</div>

		<div class="contact">
			<h3>Contact for Nguyen Loc - Humble Kind</h3>
			<a href="https://www.facebook.com/nguyenloc.05/"><img
				src="https://cdn-icons-png.flaticon.com/128/733/733547.png"
				alt="Facebook contact" width=30"></a> <a
				href="https://www.instagram.com/humblekind555/"><img
				src="https://cdn-icons-png.flaticon.com/128/174/174855.png"
				alt="Instagram contact" width=30"></a>
		</div>
	</footer>
</body>
</html>