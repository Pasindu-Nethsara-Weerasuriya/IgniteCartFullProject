/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Cart;
import hibernate.HibernateUtil;
import hibernate.Product;
import hibernate.Users;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pneth
 */
@WebServlet(name = "DeleteFromCart", urlPatterns = {"/DeleteFromCart"})
public class DeleteFromCart extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        //get the parameter from request
        String productId = request.getParameter("prId");
        
        //System.out.println(productId);
        
        if (!Util.isInteger(productId)) {
            
            responseObject.addProperty("message", "1");//invalid product
            
        }else{
            
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();
            
            Users users = (Users) request.getSession().getAttribute("user");
            
            if (users == null) {
                
                responseObject.addProperty("message", "2");//Please login to delete products
                
            }else{
                
                Criteria c1 = s.createCriteria(Cart.class);
                c1.add(Restrictions.eq("users", users));
                
                if (c1.list().isEmpty()) {
                    
                    responseObject.addProperty("message", "3");//No user found
                    
                }else{
                    
                    Product product = (Product) s.get(Product.class, Integer.parseInt(productId));
                    
                    //check the product is in the cart from same user
                    Criteria c2 = s.createCriteria(Cart.class);
                    c2.add(Restrictions.eq("users", users));//check the user is add this product before delete
                    c2.add(Restrictions.eq("product", product));
                    
                    //get teh unique result set from cart
                    Cart cart = (Cart) c2.uniqueResult();
                    
                    if (cart == null) {
                        
                        responseObject.addProperty("message", "5");//Can't find product
                        
                    }else{                                            
                        
                        s.delete(cart);
                        s.beginTransaction().commit();
                        responseObject.addProperty("message", "4");
                        
                    }                    
                    
                }
                
            }
            
            s.close();
            responseObject.addProperty("status", true);
            
        }
        
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));
        
    }    
    
}
