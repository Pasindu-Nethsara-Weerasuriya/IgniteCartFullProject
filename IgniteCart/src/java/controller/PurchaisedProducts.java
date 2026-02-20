/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.HibernateUtil;
import hibernate.OrderItem;
import hibernate.Orders;
import hibernate.Users;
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
@WebServlet(name = "PurchaisedProducts", urlPatterns = {"/PurchaisedProducts"})
public class PurchaisedProducts extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        //get the session from user
        
        Users users = (Users) request.getSession().getAttribute("user");
        
        if (users == null) {
            
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); //please login again
            
        }else{
            
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();
            
            //get the data from orders in same user
            Criteria c1 = s.createCriteria(Orders.class);
            c1.add(Restrictions.eq("users", users));
            
            if (c1.list().isEmpty()) {
                
                responseObject.addProperty("messaeg", "1");//please buy products before view history
                
            }else{
                
                List<Orders> orderseList = c1.list();
                List<OrderItem> allOrderItems = new ArrayList<>();
                
                if (orderseList.isEmpty()) {
                    
                    responseObject.addProperty("message", "please purchaised product to view");
                    
                }else{
                    
                    //get the orders from order list
                    for(Orders orders:orderseList){
                        
                        //get the order items from orer item table using orders
                        Criteria c2 = s.createCriteria(OrderItem.class);
                        c2.add(Restrictions.eq("orders", orders));

                        List<OrderItem> orderItemList = c2.list();

                        for(OrderItem orderItem:orderItemList){

                            orderItem.getOrders().setUsers(null);
                            orderItem.getOrders().setAddress(null);   
                            orderItem.getProduct().setAdmin(null);

                        }
                        
                        allOrderItems.addAll(orderItemList);

                        responseObject.add("orderList", gson.toJsonTree(allOrderItems));                        
                        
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
