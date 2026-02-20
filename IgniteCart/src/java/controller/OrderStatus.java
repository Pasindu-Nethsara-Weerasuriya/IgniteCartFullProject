/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Admin;
import hibernate.HibernateUtil;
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

/**
 *
 * @author pneth
 */
@WebServlet(name = "OrderStatus", urlPatterns = {"/OrderStatus"})
public class OrderStatus extends HttpServlet {    

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        //get the admin from session and store the admin
        Admin admin = (Admin) request.getSession().getAttribute("admin");
        
        if (admin == null) {
            
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);//login again
            
        }else{
            
            // if the admin is in
            
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();
            
            //get the order status from order status table            
            Criteria c1 = s.createCriteria(hibernate.OrderStatus.class);
            
            if (c1.list().isEmpty()) {
                
                //if the order status list is empty
                responseObject.addProperty("message", "Something is wrong in order status,please check");
                
            }else{
                
                List<OrderStatus> orderStatuseList = c1.list();
                
                responseObject.add("orderStatusList", gson.toJsonTree(orderStatuseList));
                
            }
                responseObject.addProperty("status", true);
            
            s.close();
            
        }
        
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));
        
    }    
    
}
