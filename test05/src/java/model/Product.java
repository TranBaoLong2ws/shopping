/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Asus
 */
public class Product {
    int id,quantity, id_category;
    String image,name;
    double price ;
    boolean status;

    public Product(int id, int quantity, int id_category, String image, String name, double price, boolean status) {
        this.id = id;
        this.quantity = quantity;
        this.id_category = id_category;
        this.image = image;
        this.name = name;
        this.price = price;
        this.status = status;
    }
    public Product(ResultSet rs) throws SQLException {
        this.id = rs.getInt("id");
        this.image = rs.getString("image");
        this.name = rs.getString("name");
        this.price = rs.getDouble("price");
        this.quantity = 1;
    }
    
    

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getId_category() {
        return id_category;
    }

    public void setId_category(int id_category) {
        this.id_category = id_category;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
    
    
    
}
