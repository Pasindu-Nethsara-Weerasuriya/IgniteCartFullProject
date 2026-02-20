/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Admin;
import hibernate.HibernateUtil;
import hibernate.OrderItem;
import hibernate.Orders;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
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
@WebServlet(name = "loadOrderDetails", urlPatterns = {"/loadOrderDetails"})
public class loadOrderDetails extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        Admin admin = (Admin) request.getSession().getAttribute("admin");
        
        if (admin == null) {
            
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); //please lohin to view orders
            
        }else{
            
            //if admin in            
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();
            
            Criteria c1 = s.createCriteria(Orders.class);//get teh order detais from order class
            
            if (c1.list().isEmpty()) {
                
                responseObject.addProperty("message", "No order details Found");
                
            }else{
                
                List<Orders> orderseList = c1.list(); //add order details to list
                List<OrderItem> allItemList = new ArrayList<>(); // add order items details to the ar ray list
                
                for(Orders orders:orderseList){
                    
                    orders.getUsers().setPassword(null);
                    orders.getUsers().setVerification_code(null);
                    
                    //get the order items from oredr item table
                    Criteria c2 = s.createCriteria(OrderItem.class);
                    c2.add(Restrictions.eq("orders", orders));                                    
                    
                    List<OrderItem> orderItemList = c2.list(); //set the prder items to list
                    
                    for(OrderItem orderItem : orderItemList){
                        
                        orderItem.getOrders().getUsers().setPassword(null);
                        orderItem.getOrders().getUsers().setUid(-1);
                        orderItem.getProduct().setAdmin(null);
                        orderItem.getOrders().getUsers().setVerification_code(null);
                        
                    }
                    
                    allItemList.addAll(orderItemList); //set item dta to array list
                    
                    responseObject.add("orderList", gson.toJsonTree(allItemList));
                    
                }
                
                responseObject.addProperty("status", true);
                
            }
            
            s.close();
            
        }
        
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));
        
    }    

}
