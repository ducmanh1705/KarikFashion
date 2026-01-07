package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.CartItem;
import model.Order;
import model.Product;

public class OrderDAO {

	public int createOrder(
	        int userId,
	        String receiverName,
	        String receiverPhone,
	        String receiverAddress,
	        String note,
	        int total
	) {

	    String sql =
	        "insert into orders(user_id, receiver_name, receiver_phone, receiver_address, note, total, status) " +
	        "values(?, ?, ?, ?, ?, ?, 'pending')";

	    try (Connection conn = DatabaseConnect.getConnection();
	         PreparedStatement ps =
	             conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

	        ps.setInt(1, userId);
	        ps.setString(2, receiverName);
	        ps.setString(3, receiverPhone);
	        ps.setString(4, receiverAddress);
	        ps.setString(5, note);
	        ps.setInt(6, total);

	        ps.executeUpdate();

	        ResultSet rs = ps.getGeneratedKeys();
	        if (rs.next()) return rs.getInt(1);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return -1;
	}
	public void insertOrderItems(int orderId, List<CartItem> items) {

	    String sql =
	        "insert into order_items(order_id, product_id, price, quantity) " +
	        "values(?, ?, ?, ?)";

	    try (Connection conn = DatabaseConnect.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        for (CartItem it : items) {
	            ps.setInt(1, orderId);
	            ps.setInt(2, it.getProduct().getId());
	            ps.setInt(3, it.getProduct().getPrice());
	            ps.setInt(4, it.getQuantity());
	            ps.addBatch();
	        }

	        ps.executeBatch();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}



    /* =======================
       2. CHECK ĐƠN CỦA USER
       ======================= */
    public boolean isOrderOfUser(int orderId, int userId) {
        String sql = "select 1 from orders where id = ? and user_id = ?";
        try (Connection c = DatabaseConnect.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ps.setInt(2, userId);
            return ps.executeQuery().next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /* =======================
       3. LẤY ĐƠN THEO USER
       ======================= */
    public List<Order> getOrdersByUser(int userId) {
        List<Order> list = new ArrayList<>();
        String sql = "select * from orders where user_id = ? order by created_at desc";

        try (Connection c = DatabaseConnect.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Order o = new Order();
                o.setId(rs.getInt("id"));
                o.setUserId(rs.getInt("user_id"));
                o.setTotal(rs.getInt("total"));
                o.setStatus(rs.getString("status"));
                o.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(o);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /* =======================
       4. LẤY 1 ĐƠN
       ======================= */
    public Order getOrderById(int orderId) {
        String sql = "select * from orders where id = ?";
        try (Connection c = DatabaseConnect.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Order o = new Order();
                o.setId(rs.getInt("id"));
                o.setUserId(rs.getInt("user_id"));
                o.setReceiverName(rs.getString("receiver_name"));
                o.setReceiverPhone(rs.getString("receiver_phone"));
                o.setReceiverAddress(rs.getString("receiver_address"));
                o.setNote(rs.getString("note"));

                o.setTotal(rs.getInt("total"));
                o.setStatus(rs.getString("status"));
                o.setCreatedAt(rs.getTimestamp("created_at"));
                return o;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<CartItem> getOrderItemsWithProduct(int orderId) {

        List<CartItem> list = new ArrayList<>();

        String sql =
            "SELECT oi.product_id, oi.price, oi.quantity, " +
            "       p.name, p.imageURL1 " +
            "FROM order_items oi " +
            "JOIN products p ON oi.product_id = p.id " +
            "WHERE oi.order_id = ?";

        try (Connection conn = DatabaseConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Product p = new Product();
                p.setId(rs.getInt("product_id"));
                p.setName(rs.getString("name"));
                p.setPrice(rs.getInt("price"));
                p.setImageURL1(rs.getString("imageURL1")); 

                CartItem item = new CartItem();
                item.setProduct(p);
                item.setQuantity(rs.getInt("quantity"));

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }


}
