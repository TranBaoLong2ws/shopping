/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import data.dao.Database;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
import model.Category;
import model.Product;

/**
 *
 * @author Asus
 */
@WebServlet(name = "HomeServlet", urlPatterns = {"/home"})
public class HomeServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet HomeServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet HomeServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

 
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Bỏ qua nếu truy cập file trong thư mục assets
    String uri = request.getRequestURI();
    if (uri.startsWith(request.getContextPath() + "/assets/")) {
        return; // Cho Tomcat tự xử lý file ảnh/css/js
    }
        List <Category> ListCategorys = Database.getCategoryDao().findAll();
        request.setAttribute("listCategory", ListCategorys);
        
        List <Product> ListProducts = Database.getProductDao().findAll();
        request.setAttribute("listProduct", ListProducts);
        
        request.setAttribute("title", "Home Page ...");
        
        String id_category = request.getParameter("id_category");
        request.setAttribute("id_category", id_category);
        
        addProductToCart(request);
        
        request.getRequestDispatcher("./views/home.jsp").include(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }


    
    void addProductToCart (HttpServletRequest request){
        int id_product;
        try {
            id_product = Integer.parseInt(request.getParameter("id_product"));
        } catch (Exception e) {
            id_product =0;
       
        }
        
        List<Product> cart = (List<Product>)request.getSession().getAttribute("cart");

        if (cart==null) cart = new ArrayList<>();
        if (id_product > 0 ){
            Product product = Database.getProductDao().findProduct(id_product);
            boolean isProductInCart = false;
            for (Product pro: cart){
                if (pro.getId()==id_product){
                    pro.setQuantity( pro.getQuantity()+ 1);
                    isProductInCart = true;
                    break;
                }
//                if (!isProductInCart) {
//                     
//                    if (product != null){
//                        product.setQuantity(1);
//                        cart.add(product);
//                    }
//            
//                }            
            }
            
               if (!isProductInCart) {
                     
                    if (product != null){
                        product.setQuantity(1);
                        cart.add(product);
                    }
            
                }  
            request.getSession().setAttribute("cart", cart);
        }
    }
    
    
 

}
