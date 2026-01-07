<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Giỏ hàng</title>

<style>
.cart {
	width: 80%;
	margin: 30px auto;
}

.cart table {
	width: 100%;
	border-collapse: collapse;
}

.cart th, .cart td {
	border: 1px solid #ccc;
	padding: 10px;
	text-align: center;
}

.cart img {
	width: 70px;
	border-radius: 6px;
}

.cart button {
	padding: 6px 12px;
	border-radius: 6px;
	border: 1px solid #ccc;
	cursor: pointer;
}

.empty {
	text-align: center;
	padding: 30px;
	color: #666;
}

.actions {
	margin-top: 20px;
	display: flex;
	justify-content: space-between;
	align-items: center;
	gap: 12px;
}

.qty-form {
	display: flex;
	justify-content: center;
	gap: 6px;
	align-items: center;
}

.qty-form input[type="number"] {
	width: 70px;
	padding: 6px;
	border: 1px solid #ccc;
	border-radius: 6px;
	text-align: center;
}

.summary {
	font-weight: bold;
}

/* form thanh toán ẩn */
.pay-form {
	margin-top: 18px;
	border: 1px solid #ccc;
	border-radius: 8px;
	padding: 14px;
	display: none;
	background: #fff;
}

.pay-form h3 {
	margin: 0 0 12px 0;
}

.pay-form .row {
	margin: 10px 0;
	text-align: left;
}

.pay-form label {
	display: block;
	margin-bottom: 6px;
	font-weight: bold;
}

.pay-form input, .pay-form textarea {
	width: 100%;
	padding: 8px;
	border: 1px solid #ccc;
	border-radius: 6px;
}

.pay-form .btns {
	display: flex;
	justify-content: flex-end;
	gap: 10px;
	margin-top: 10px;
}

.readonly {
	background: #f5f5f5;
}
</style>
</head>

<body>
	<jsp:include page="header.jsp" />

	<div class="cart">

		<c:if test="${empty items}">
			<div class="empty" style="height: 50vh;">Giỏ hàng của bạn đang
				trống.</div>
		</c:if>

		<c:if test="${not empty items}">
			<table>
				<tr>
					<th>Chọn</th>
					<th>Ảnh</th>
					<th>Tên</th>
					<th>Giá</th>
					<th>Số lượng</th>
					<th>Thành tiền</th>
					<th>Xóa</th>
				</tr>

				<c:forEach var="it" items="${items}">
					<tr data-productid="${it.product.id}"
						data-price="${it.product.price}" data-qty="${it.quantity}">
						<td><input type="checkbox" class="pick"
							value="${it.product.id}" onchange="recalc()"></td>

						<td><img src="${it.product.imageURL1}"></td>
						<td>${it.product.name}</td>
						<td>${it.product.price}đ</td>

						<td>
							<form class="qty-form" action="cart" method="post">
								<input type="hidden" name="action" value="update"> <input
									type="hidden" name="id" value="${it.product.id}"> <input
									type="number" name="qty" min="0" value="${it.quantity}">
								<button type="submit">OK</button>
							</form> <small>(Nhập 0 để xóa)</small>
						</td>

						<td>${it.product.price * it.quantity}đ</td>

						<td>
							<form action="cart" method="post">
								<input type="hidden" name="action" value="remove"> <input
									type="hidden" name="id" value="${it.product.id}">
								<button type="submit">Xóa</button>
							</form>
						</td>
					</tr>
				</c:forEach>
			</table>

			<div class="actions">
				<div class="summary">
					Tổng theo tick: <span id="pickedTotal">0</span>đ
				</div>

				<button type="button" onclick="openPayForm()"
					style="font-weight: bold;">Thanh toán món đã chọn</button>
			</div>

			<!-- ✅ FORM THANH TOÁN NGAY TRANG, POST về /cart -->
			<div id="payForm" class="pay-form">
				<h3>Thông tin nhận hàng</h3>

				<form id="checkoutForm" action="order" method="post">
					<input type="hidden" name="action" value="checkout">

					<div class="row">
						<label>Tên đăng nhập</label> <input class="readonly" type="text"
							value="${sessionScope.user.userName}" readonly>
					</div>

					<div class="row">
						<label>Tên người nhận</label> <input type="text"
							name="receiverName" required>
					</div>

					<div class="row">
						<label>Số điện thoại</label> <input type="text"
							name="receiverPhone" required>
					</div>

					<div class="row">
						<label>Địa chỉ nhận hàng</label>
						<textarea name="receiverAddress" rows="3" required></textarea>
					</div>

					<div class="row">
						<label>Ghi chú (không bắt buộc)</label>
						<textarea name="note" rows="2"></textarea>
					</div>

					<input type="hidden" id="pickedTotalInput" name="pickedTotal"
						value="0">

					<div class="btns">
						<button type="button" onclick="closePayForm()">Hủy</button>
						<button type="submit" style="font-weight: bold;">Xác nhận
							đặt hàng</button>
					</div>
				</form>
			</div>

		</c:if>
	</div>

	<script>
		function recalc() {
			var total = 0;
			var rows = document.querySelectorAll("tr[data-productid]");
			for (var i = 0; i < rows.length; i++) {
				var row = rows[i];
				var checkbox = row.querySelector("input.pick");
				if (checkbox && checkbox.checked) {
					var price = parseInt(row.getAttribute("data-price") || "0");
					var qty = parseInt(row.getAttribute("data-qty") || "0");
					total += price * qty;
				}
			}
			document.getElementById("pickedTotal").innerText = total;
			document.getElementById("pickedTotalInput").value = total;
		}

		function openPayForm() {
			var checked = document.querySelectorAll("input.pick:checked");
			if (checked.length === 0) {
				alert("Bạn chưa chọn sản phẩm nào để thanh toán.");
				return;
			}
			document.getElementById("payForm").style.display = "block";
		}

		function closePayForm() {
			document.getElementById("payForm").style.display = "none";
		}

		// ✅ trước khi submit checkout: nhét productId đã tick vào form
		document
				.getElementById("checkoutForm")
				.addEventListener(
						"submit",
						function(e) {
							// xóa hidden cũ
							var olds = this
									.querySelectorAll("input[name='productId']");
							for (var i = 0; i < olds.length; i++)
								olds[i].remove();

							var checked = document
									.querySelectorAll("input.pick:checked");
							if (checked.length === 0) {
								e.preventDefault();
								alert("Bạn chưa chọn sản phẩm nào để thanh toán.");
								return;
							}

							for (var i = 0; i < checked.length; i++) {
								var hidden = document.createElement("input");
								hidden.type = "hidden";
								hidden.name = "productId";
								hidden.value = checked[i].value;
								this.appendChild(hidden);
							}
						});
	</script>

	<jsp:include page="footer.jsp" />
</body>
</html>
