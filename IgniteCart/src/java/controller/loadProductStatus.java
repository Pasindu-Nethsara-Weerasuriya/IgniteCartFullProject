/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.HibernateUtil;
import hibernate.Status;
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
@WebServlet(name = "loadProductStatus", urlPatterns = {"/loadProductStatus"})
public class loadProductStatus extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        //criteria search for get status
        
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session s = sf.openSession();
        
        Criteria c1 = s.createCriteria(Status.class);
        
        if (c1.list().isEmpty()) {
            
            //if list is empty
            
            responseObject.addProperty("message", "Please check Status table,Contact delevlopers for more details");
            
        }else{
            
            List<Status> statuseList = c1.list();
            
           responseObject.add("statusList", gson.toJsonTree(statuseList));
            
        }
        
        s.close();
        responseObject.addProperty("status", true);
        
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));
        
    }    

}
