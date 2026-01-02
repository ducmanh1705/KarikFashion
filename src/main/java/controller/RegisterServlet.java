package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.UserDAO;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");

        String userName = req.getParameter("userNameR");
        String password = req.getParameter("passwordR");
        String again    = req.getParameter("againPassword");

        // validate rỗng
        if (userName == null || userName.trim().isEmpty()
                || password == null || password.isEmpty()
                || again == null || again.isEmpty()) {

            req.setAttribute("err", "Vui lòng nhập đầy đủ thông tin");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        // check nhập lại mật khẩu
        if (!password.equals(again)) {
            req.setAttribute("err", "Mật khẩu nhập lại không khớp");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        // check tồn tại tài khoản
        boolean existed = userDAO.exitsAlreadyAccount(userName);
        if (existed) {
            req.setAttribute("err", "Tài khoản đã có người đăng ký trước đó");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        // đăng ký
        boolean ok = userDAO.Register(userName, password);
        if (!ok) {
            req.setAttribute("err", "Đăng ký thất bại, thử lại sau");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        // thành công -> về login
        resp.sendRedirect("login.jsp"); // hoặc "login" nếu bạn có LoginServlet /login
    }
}
