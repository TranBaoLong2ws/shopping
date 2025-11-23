/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data.driver;
import data.utils.Constants;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 *
 * @author Asus
 */
public class MySQLDriver {
//   public static Connection getConnection(){
//
//    try {
//
//        Class.forName("com.mysql.cj.jdbc.Driver");
//
//        try {
//
//            return DriverManager.getConnection(Constants.URL_DB, Constants.USER, Constants.PASS);
//
//        } catch (SQLException ex) {
//
//            ex.printStackTrace(); // ⚡ thêm dòng này để thấy lỗi SQL
//
//        }
//
//    } catch (ClassNotFoundException ex) {
//
//        ex.printStackTrace(); // ⚡ thêm dòng này để thấy lỗi driver
//
//    }
//
//    return null;
//
//}
   
   
public static Connection getConnection() {
       
    
    Connection con = null;
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection(Constants.URL_DB, Constants.USER, Constants.PASS);
        System.out.println(" Kết nối MySQL thành công!");
    } catch (ClassNotFoundException e) {
        System.out.println(" Không tìm thấy driver MySQL: " + e.getMessage());
    } catch (SQLException e) {
        System.out.println(" Lỗi kết nối MySQL: " + e.getMessage());
    }
    return con;
}

}
