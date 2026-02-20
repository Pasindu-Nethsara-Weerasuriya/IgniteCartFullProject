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
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pneth
 */
@WebServlet(name = "LoadCartDetails", urlPatterns = {"/LoadCartDetails"})
public class LoadCartDetails extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        Gson gson = new Gson();
        
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session s = sf.openSession();
        
        //get the user from session and store it in teh users variable        
        Users users = (Users) request.getSession().getAttribute("user");
        
        //check if the session have user
        if (users == null) {
                    
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); //please sign
            
        }else{
            
            //if the user in session, check the users data from cart
            Criteria c1 = s.createCriteria(Cart.class);
            c1.add(Restrictions.eq("users", users));
            
            if (c1.list().isEmpty()) {
                
                responseObject.addProperty("message", "2");//invalid details
                System.out.println("no user");
                
            }else{                           
                //user data is same as user data in cart                       
                
                Criteria c2 = s.createCriteria(Cart.class);
                List<Cart> cartList = c2.list();
                
                //hide the sencitive data
                for(Cart cart: cartList){
                    
                    cart.getProduct().setAdmin(null);
                    cart.setUsers(null);
                    
                }
                
                responseObject.add("cartList", gson.toJsonTree(cartList));
                
                //System.out.println("User in");
                
            }
            
            responseObject.addProperty("status", true);
            
        }
        
        s.close();
        
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));
        
        
    }    
    

}
