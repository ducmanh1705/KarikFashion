<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Karik Fashion</title>
</head>
<style>
body{
    margin: 0;
    min-height: 100vh;
    display: flex;
    justify-content: center;
    align-items: center;
    background: #f5f6fa;
    font-family: Arial, sans-serif;
}

.login{
    width: 380px;
    padding: 40px;
    background: #fff;
    border: 1px solid #ccc;
    border-radius: 8px;

}

.login img{
	display: block;
    margin: auto;
    
}

.login h2{
    margin-bottom: 20px;
    text-align: center;
}

.login input[type="text"],
.login input[type="password"]{
    width: 100%;
    padding: 8px 10px;
    border: 1px solid #ccc;
    border-radius: 5px;
}

/* checkbox */
.login label{
    display: inline-flex;
    align-items: center;
    gap: 6px;
    font-size: 14px;
}

/* button */
.login button{
	display: block;
    padding: 8px 20px;
    border-radius: 5px;
    border: 1px solid #333;
    background: #fff;
    cursor: pointer;
    margin: auto;
}

.login button:hover{
    background: #eee;
}

/* links */
.login a{
    margin: 0 8px;
    font-size: 14px;
    text-decoration: none;
    color: #000;
}

.login a:hover{
    text-decoration: underline;
}

/* ===== RESPONSIVE ===== */
@media (max-width: 480px){
    .login{
        width: 100%;
        margin: 0 16px;
        padding: 24px;
    }

    .login h2{
        font-size: 18px;
    }

    .login input{
        font-size: 14px;
    }

    .login button{
        width: 100%;
    }

    .login a{
        display: block;
        margin: 6px 0;
    }
}

</style>

<body>
    
        <div class="login">
            <form action="login" method="post" autocomplete="on">
            	<img src="https://cdn-icons-png.flaticon.com/128/8142/8142533.png" width="50">
                <h2>Đăng nhập</h2>

                <input type="text" name="userName" autocomplete="username" placeholder="Tài khoản" required><br><br>
                <input type="password" name="password" autocomplete="current-password" placeholder="Mật khẩu" required><br><br>
				<c:if test="${not empty err}">
    				<p style="color:red">${err}</p>
				</c:if><br>
				
                <button type="submit">Đăng nhập</button><br><br>
                <a href="clientHome">Quay lại</a>
                <a href="register.jsp">Chưa có tài khoản</a>
            </form>
        </div>
    
</body>
</html>
    