/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.impl;

import com.mysql.cj.xdevapi.Statement;
import data.dao.CategoryDao;

import java.sql.Connection;

import java.sql.PreparedStatement;

import java.sql.ResultSet;

import java.sql.SQLException;

import java.util.ArrayList;

import java.util.List;

import model.Category;

import data.driver.MySQLDriver;
import java.util.logging.Level;
import java.util.logging.Logger;

 
/**
 *
 * @author Asus
 */
public class CategoryImpl implements CategoryDao {

    @Override
    public List<Category> findAll() {
//       List<Category> categorys = new ArrayList<>();
//        Connection con = MySQLDriver.getConnection();
//       String sql = " select * from categories";
//        try {
//            PreparedStatement stmt = con.prepareStatement(sql);
//            ResultSet re = stmt.executeQuery();
//            
//            while (re.next()){
//                int id = re.getInt("id");
//                String name = re.getString("name");
//                categorys.add(new Category(id,name));
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(CategoryImpl.class.getName()).log(Level.SEVERE, null, ex);
//        }
//        return categorys ;
        List<Category> listCategorys = new ArrayList<>();
        String sql = " SELECT * FROM CATEGORIES";
        
        try (
                Connection con = MySQLDriver.getConnection();             
                PreparedStatement stmt = con.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();
                ) {
            
            while (rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                listCategorys.add(new Category(id, name));
            }
            
        } catch (SQLException e) {
            Logger.getLogger(CategoryImpl.class.getName()).log(Level.SEVERE, null, e);
            System.out.println(" Lỗi SQL khi truy vấn categories: " + e.getMessage());
        }
 
        return listCategorys;
    }
    

    @Override
    public void insert(String name) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void delete(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(int id, String name, String newName) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
