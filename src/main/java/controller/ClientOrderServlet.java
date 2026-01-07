package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import dao.CartDAO;
import dao.OrderDAO;
import model.CartItem;
import model.Order;
import model.User;

@WebServlet("/order")
public class ClientOrderServlet extends HttpServlet {

    private final OrderDAO orderDAO = new OrderDAO();

    /* =======================
       GET: DANH SÁCH ĐƠN / CHI TIẾT ĐƠN
       ======================= */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User user = (session == null) ? null : (User) session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String idRaw = req.getParameter("id");

        // ===== CHI TIẾT ĐƠN =====
        if (idRaw != null) {
            int orderId;
            try {
                orderId = Integer.parseInt(idRaw);
            } catch (Exception e) {
                resp.sendRedirect("order");
                return;
            }

            // 1. Check quyền
            if (!orderDAO.isOrderOfUser(orderId, user.getId())) {
                session.setAttribute("msg", "Bạn không có quyền xem đơn này!");
                resp.sendRedirect("order");
                return;
            }

            // 2. Lấy order + items
            Order order = orderDAO.getOrderById(orderId);
            List<CartItem> items = orderDAO.getOrderItemsWithProduct(orderId);

            if (order == null) {
                resp.sendRedirect("order");
                return;
            }

            // 3. Set attribute
            req.setAttribute("order", order);
            req.setAttribute("items", items);

            req.getRequestDispatcher("order-item.jsp").forward(req, resp);
            return;
        }

        // ===== DANH SÁCH ĐƠN =====
        List<Order> orders = orderDAO.getOrdersByUser(user.getId());
        req.setAttribute("orders", orders);
        req.getRequestDispatcher("order.jsp").forward(req, resp);
    }

    /* =======================
       POST: CHECKOUT
       ======================= */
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

        String action = req.getParameter("action");
        if (!"checkout".equals(action)) {
            resp.sendRedirect("cart");
            return;
        }

        String receiverName = req.getParameter("receiverName");
        String receiverPhone = req.getParameter("receiverPhone");
        String receiverAddress = req.getParameter("receiverAddress");
        String note = req.getParameter("note");

        String[] rawIds = req.getParameterValues("productId");
        if (rawIds == null || rawIds.length == 0) {
            session.setAttribute("msg", "Bạn chưa chọn sản phẩm nào!");
            resp.sendRedirect("cart");
            return;
        }

        // 👉 LẤY ĐÚNG MÓN ĐÃ TICK
        CartDAO cartDAO = new CartDAO();
        int[] productIds = parseIds(rawIds);
        List<CartItem> items =
                cartDAO.getItemsByProductIds(user.getId(), productIds);

        if (items.isEmpty()) {
            resp.sendRedirect("cart");
            return;
        }

        // 👉 TÍNH TOTAL SERVER
        int total = 0;
        for (CartItem it : items) {
            total += it.getProduct().getPrice() * it.getQuantity();
        }

        // 👉 TẠO ORDER
        int orderId = orderDAO.createOrder(
                user.getId(),
                receiverName,
                receiverPhone,
                receiverAddress,
                note == null ? "" : note,
                total
        );

        if (orderId == -1) {
            resp.sendRedirect("cart");
            return;
        }

        // 👉 INSERT ORDER_ITEMS
        orderDAO.insertOrderItems(orderId, items);

        // 👉 XOÁ ĐÚNG MÓN ĐÃ THANH TOÁN
        cartDAO.removeMany(user.getId(), productIds);

        resp.sendRedirect("order?id=" + orderId);
    }
    private int[] parseIds(String[] raw) {
        int[] ids = new int[raw.length];
        for (int i = 0; i < raw.length; i++) {
            ids[i] = Integer.parseInt(raw[i]);
        }
        return ids;
    }


}
