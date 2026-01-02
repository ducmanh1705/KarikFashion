package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.User;
import util.PasswordUtil;

public class UserDAO {
	
	//Login
	public User Login(String userName, String password) {
	    String sql = "select * from users where userName = ?";

	    try (Connection conn = DatabaseConnect.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, userName);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            String hash = rs.getString("password");

	            if (PasswordUtil.check(password, hash)) {
	                User u = new User();
	                u.setId(rs.getInt("id"));
	                u.setUserName(userName);
	                return u;
	            }
	        }
	    }
	    catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}

	//Register
	public boolean Register(String userName, String password) {
	    String sql = "insert into users(userName, password) values (?, ?)";

	    try (Connection conn = DatabaseConnect.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        String hash = PasswordUtil.hash(password);

	        ps.setString(1, userName);
	        ps.setString(2, hash);

	        return ps.executeUpdate() > 0;
	    }
	    catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}


	
	// Test exits alrealy account
	public boolean exitsAlreadyAccount(String userName) {
	    String sql = "select 1 from users where userName = ?";
	    try (Connection conn = DatabaseConnect.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, userName);
	        ResultSet rs = ps.executeQuery();
	        return rs.next(); // có tồn tại -> true, không -> false

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}

}
