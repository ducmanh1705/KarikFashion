
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.Product;

public class ProductDAO {

	// Filter products
	public List<Product> searchFilterProduct(String type) {
		List<Product> productList = new ArrayList<>();
		String sql = "select * from products where type like ?";
		try (Connection conn = DatabaseConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, "%" + type + "%");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				Product product = new Product();
				product.setId(rs.getInt("id"));
				product.setName(rs.getString("name"));
				product.setColor(rs.getString("color"));
				product.setSize(rs.getString("size"));
				product.setType(rs.getString("type"));
				product.setPrice(rs.getInt("price"));
				product.setImageURL1(rs.getString("imageURL1"));
				product.setImageURL2(rs.getString("imageURL2"));
				product.setImageURL3(rs.getString("imageURL3"));

				productList.add(product);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return productList;
	}

	// Search products
	public List<Product> searchProduct(String name) {
		List<Product> productList = new ArrayList<>();
		String sql = "select * from products where name like ?";
		try (Connection conn = DatabaseConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, "%" + name + "%");

			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Product product = new Product();
				product.setId(rs.getInt("id"));
				product.setName(rs.getString("name"));
				product.setColor(rs.getString("color"));
				product.setSize(rs.getString("size"));
				product.setType(rs.getString("type"));
				product.setPrice(rs.getInt("price"));
				product.setImageURL1(rs.getString("imageURL1"));
				product.setImageURL2(rs.getString("imageURL2"));
				product.setImageURL3(rs.getString("imageURL3"));

				productList.add(product);
				
				

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return productList;
	}
	// Integer int number; // number: 1,2,3,4
	// float mm; // 3,4 ; 4,5
	// kiểu_dữ_liệu tên_biến
	// kiểu_trả_về tên_hàm
	//modifile
	// kiểu trả về là string là chuỗi thì nó sẽ phải trả về là chuỗi
	public int hello() {
		int Nam=1;
		return Nam;
	}
	// Integer, List, do Java cung cấp Class
	// do mình cung cấp do mình viết các class chứa các tham số
	//Lúc này product là 1 đối tượng
	
	// List<Product>
	
	
	// View all products
	public List<Product> getAllProducts() {
		List<Product> productList = new ArrayList<>();
		String sql = "select * from products ";
		try (Connection conn = DatabaseConnect.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Product product = new Product();
				product.setId(rs.getInt("id"));
				product.setName(rs.getString("name"));
				product.setColor(rs.getString("color"));
				product.setSize(rs.getString("size"));
				product.setType(rs.getString("type"));
				product.setPrice(rs.getInt("price"));
				product.setImageURL1(rs.getString("imageURL1"));
				product.setImageURL2(rs.getString("imageURL2"));
				product.setImageURL3(rs.getString("imageURL3"));

				productList.add(product);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return productList;

	}
	
	// View detail product
	public Product getProductById(int id) {
	    String sql = "SELECT * FROM products WHERE id = ?";
	    try (Connection conn = DatabaseConnect.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setInt(1, id);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            Product product = new Product();
	            product.setId(rs.getInt("id"));
	            product.setName(rs.getString("name"));
	            product.setColor(rs.getString("color"));
	            product.setSize(rs.getString("size"));
	            product.setType(rs.getString("type"));
	            product.setPrice(rs.getInt("price"));
	            product.setImageURL1(rs.getString("imageURL1"));
	            product.setImageURL2(rs.getString("imageURL2"));
	            product.setImageURL3(rs.getString("imageURL3"));
	            return product;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}

}
