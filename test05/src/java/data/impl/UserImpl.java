/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.impl;

import java.sql.Connection;
import data.dao.UsersDao;
import data.driver.MySQLDriver;
import data.utils.API;
import model.Users;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Asus
 */
public class UserImpl implements UsersDao{
    Connection con = MySQLDriver.getConnection();

    @Override
    public Users findUser(String emailphone, String password) {
       
        String sql ;
        if (emailphone.contains("@")){
           sql = " select * from users where email = '" +emailphone+ "' and" + " password= '" + API.getMd5(password) +"'" ;           
           
        } else {
            sql = " select * from users where phone = '" +emailphone+ "' and" + "  password= '" + API.getMd5(password) +"'" ; 
        }
 
        try {
         PreparedStatement preparedStatement = con.prepareStatement(sql);
             ResultSet rs = preparedStatement.executeQuery();
             if (rs.next()) return new Users(rs);
        } catch (SQLException ex) {
            Logger.getLogger(UserImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
       
        return null;
        
    }
    
    @Override
    public Users findUser(String emailphone){
        String sql ;
        if (emailphone.contains("@")){
           sql = " select * from users where email = '" +emailphone+ "' ";          
        } else {
            sql = " select * from users where phone = '" +emailphone+ "' ";
        }
 
        try {
         PreparedStatement preparedStatement = con.prepareStatement(sql);
             ResultSet rs = preparedStatement.executeQuery();
             if (rs.next()) return new Users(rs);
        } catch (SQLException ex) {
            Logger.getLogger(UserImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
       
        return null;
        
    }
    
    @Override
    public void insertUser(String name, String email, String phone, String password){
       // String sql =" insert into users (name,email,phone,password,role) values('" + name+ "','" +email+ "','" + phone+ "','" +password+ "','')";
        String sql = " insert into users(name,email,phone,password,role) values (?,?,?,?,?)";
        try (PreparedStatement stmt = con.prepareStatement(sql);) {
            
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, phone);
            stmt.setString(4, password);
            stmt.setString(5, " ");
            
            int row = stmt.executeUpdate();
            System.out.println( row + " row(s) inserted successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        
    }
    
  
    
    
}
