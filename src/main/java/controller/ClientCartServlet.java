package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.CartDAO;
import model.CartItem;
import model.User;

@WebServlet("/cart")
public class ClientCartServlet extends HttpServlet {

    private final CartDAO cartDAO = new CartDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("user");

        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        int userId = user.getId();
        List<CartItem> items = cartDAO.getItems(userId);

        req.setAttribute("items", items);
        req.getRequestDispatcher("cart.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("user");

        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        int userId = user.getId();
        String action = req.getParameter("action");

        if (action == null) {
            resp.sendRedirect("cart");
            return;
        }

        String idRaw = req.getParameter("id");
        int productId;

        try {
            productId = Integer.parseInt(idRaw);
        } catch (Exception e) {
            resp.sendRedirect("cart");
            return;
        }

        switch (action) {
            case "add":
                cartDAO.addToCart(userId, productId);
                break;

            case "remove":
                cartDAO.remove(userId, productId);
                break;

            case "update":
                try {
                    int qty = Integer.parseInt(req.getParameter("qty"));
                    if (qty <= 0) {
                        cartDAO.remove(userId, productId);
                    } else {
                        cartDAO.updateQuantity(userId, productId, qty);
                    }
                } catch (Exception ignored) {}
                break;
        }

        resp.sendRedirect("cart");
    }
}
