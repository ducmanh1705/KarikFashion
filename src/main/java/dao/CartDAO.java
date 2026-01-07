package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.CartItem;
import model.Product;

public class CartDAO {

    private int getOrCreateCartId(int userId) {
        String findSql = "SELECT id FROM carts WHERE user_id = ?";
        String insertSql = "INSERT INTO carts(user_id) VALUES(?)";

        try (Connection conn = DatabaseConnect.getConnection()) {

            try (PreparedStatement ps = conn.prepareStatement(findSql)) {
                ps.setInt(1, userId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) return rs.getInt("id");
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(insertSql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, userId);
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) return keys.getInt(1);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean exists(int userId, int productId) {
        String sql =
            "SELECT 1 " +
            "FROM cart_items " +
            "JOIN carts ON cart_items.cart_id = carts.id " +
            "WHERE carts.user_id = ? AND cart_items.product_id = ?";

        try (Connection conn = DatabaseConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, productId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void insert(int userId, int productId) {
        int cartId = getOrCreateCartId(userId);
        if (cartId == -1) return;

        String sql =
            "INSERT INTO cart_items(cart_id, product_id, quantity) " +
            "VALUES(?, ?, 1)";

        try (Connection conn = DatabaseConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ps.setInt(2, productId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void increase(int userId, int productId) {
        int cartId = getOrCreateCartId(userId);
        if (cartId == -1) return;

        String sql =
            "UPDATE cart_items " +
            "SET quantity = quantity + 1 " +
            "WHERE cart_id = ? AND product_id = ?";

        try (Connection conn = DatabaseConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ps.setInt(2, productId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addToCart(int userId, int productId) {
        if (exists(userId, productId)) {
            increase(userId, productId);
        } else {
            insert(userId, productId);
        }
    }

    public void updateQuantity(int userId, int productId, int quantity) {
        int cartId = getOrCreateCartId(userId);
        if (cartId == -1) return;

        String sql =
            "UPDATE cart_items " +
            "SET quantity = ? " +
            "WHERE cart_id = ? AND product_id = ?";

        try (Connection conn = DatabaseConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, quantity);
            ps.setInt(2, cartId);
            ps.setInt(3, productId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void remove(int userId, int productId) {
        int cartId = getOrCreateCartId(userId);
        if (cartId == -1) return;

        String sql =
            "DELETE FROM cart_items " +
            "WHERE cart_id = ? AND product_id = ?";

        try (Connection conn = DatabaseConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);
            ps.setInt(2, productId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<CartItem> getItems(int userId) {
        List<CartItem> list = new ArrayList<>();
        int cartId = getOrCreateCartId(userId);
        if (cartId == -1) return list;

        String sql =
            "SELECT " +
            "products.id, products.name, products.color, products.size, " +
            "products.type, products.price, products.imageURL1 AS imageURL1, " +
            "cart_items.quantity " +
            "FROM cart_items " +
            "JOIN products ON cart_items.product_id = products.id " +
            "WHERE cart_items.cart_id = ?";

        try (Connection conn = DatabaseConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product p = new Product();
                    p.setId(rs.getInt("id"));
                    p.setName(rs.getString("name"));
                    p.setColor(rs.getString("color"));
                    p.setSize(rs.getString("size"));
                    p.setType(rs.getString("type"));
                    p.setPrice(rs.getInt("price"));
                    p.setImageURL1(rs.getString("imageURL1"));

                    CartItem item = new CartItem(p, rs.getInt("quantity"));
                    list.add(item);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public int getTotal(int userId) {
        int cartId = getOrCreateCartId(userId);
        if (cartId == -1) return 0;

        String sql =
            "SELECT COALESCE(SUM(products.price * cart_items.quantity), 0) AS total " +
            "FROM cart_items " +
            "JOIN products ON cart_items.product_id = products.id " +
            "WHERE cart_items.cart_id = ?";

        try (Connection conn = DatabaseConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cartId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("total");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
    
    public List<CartItem> getItemsByProductIds(int userId, int[] productIds) {
        List<CartItem> list = new ArrayList<>();
        if (productIds == null || productIds.length == 0) return list;

        int cartId = getOrCreateCartId(userId);
        if (cartId == -1) return list;

        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ");
        sb.append("products.id, products.name, products.color, products.size, ");
        sb.append("products.type, products.price, products.imageURL1 AS imageURL1, ");
        sb.append("cart_items.quantity ");
        sb.append("FROM cart_items ");
        sb.append("JOIN products ON cart_items.product_id = products.id ");
        sb.append("WHERE cart_items.cart_id = ? AND cart_items.product_id IN (");

        for (int i = 0; i < productIds.length; i++) {
            sb.append("?");
            if (i < productIds.length - 1) sb.append(",");
        }
        sb.append(")");

        try (Connection conn = DatabaseConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sb.toString())) {

            ps.setInt(1, cartId);
            for (int i = 0; i < productIds.length; i++) {
                ps.setInt(2 + i, productIds[i]);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Product p = new Product();
                    p.setId(rs.getInt("id"));
                    p.setName(rs.getString("name"));
                    p.setColor(rs.getString("color"));
                    p.setSize(rs.getString("size"));
                    p.setType(rs.getString("type"));
                    p.setPrice(rs.getInt("price"));
                    p.setImageURL1(rs.getString("imageURL1"));

                    CartItem item = new CartItem(p, rs.getInt("quantity"));
                    list.add(item);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void removeMany(int userId, int[] productIds) {
        if (productIds == null || productIds.length == 0) return;

        int cartId = getOrCreateCartId(userId);
        if (cartId == -1) return;

        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM cart_items ");
        sb.append("WHERE cart_items.cart_id = ? AND cart_items.product_id IN (");
        for (int i = 0; i < productIds.length; i++) {
            sb.append("?");
            if (i < productIds.length - 1) sb.append(",");
        }
        sb.append(")");

        try (Connection conn = DatabaseConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sb.toString())) {

            ps.setInt(1, cartId);
            for (int i = 0; i < productIds.length; i++) {
                ps.setInt(2 + i, productIds[i]);
            }
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
