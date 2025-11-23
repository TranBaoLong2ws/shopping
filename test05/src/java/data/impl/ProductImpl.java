/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.impl;
import data.dao.ProductDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import data.driver.MySQLDriver;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Category;
import model.Product;

/**
 *
 * @author Asus
 */
public class ProductImpl implements ProductDao {
    Connection con = MySQLDriver.getConnection();
    @Override
    public List<Product> findAll(){
//       List<Product> products = new ArrayList<>();
//       Connection con = MySQLDriver.getConnection();
//       String sql = " select * from product";
//        try {
//            PreparedStatement stmt = con.prepareStatement(sql);
//            ResultSet re = stmt.executeQuery();
//            
//            while (re.next()){
//                int id = re.getInt("id");
//                int id_category = re.getInt("id_category");
//                int quantity = re.getInt("quantity");
//                String name = re.getString("name");
//                String image = re.getString("image");
//                double price = re.getDouble("price");
//                boolean status = re.getBoolean("status");
//                products.add(new Product(id, quantity, id_category, image, name, price, status));
//            }
//        } catch (SQLException ex) {
//            ex.getMessage();
//        }
//        return products ;

         List<Product> products = new ArrayList<>();
        String sql = " SELECT * FROM PRODUCTS";
        
        try (
                Connection con = MySQLDriver.getConnection();             
                PreparedStatement stmt = con.prepareStatement(sql);
                ResultSet re = stmt.executeQuery();
                ) {
            
            while (re.next()){
                int id = re.getInt("id");
                int id_category = re.getInt("id_category");
                int quantity = re.getInt("quantity");
                String name = re.getString("name");
                String image = re.getString("image");
                double price = re.getDouble("price");
                boolean status = re.getBoolean("status");
                products.add(new Product(id, quantity, id_category, image, name, price, status));
            }
            
        } catch (SQLException e) {
            Logger.getLogger(CategoryImpl.class.getName()).log(Level.SEVERE, null, e);
            System.out.println(" Lỗi SQL khi truy vấn categories: " + e.getMessage());
        }
 
        return products;
    }

    @Override
    public Product findProduct(int id_product) {
        String sql = " select * from products where id=" + id_product;
        try {
            
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return new Product(rs);
        } catch (SQLException ex) {
            Logger.getLogger(ProductImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
}
