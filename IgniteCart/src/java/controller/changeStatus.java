/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Admin;
import hibernate.HibernateUtil;
import hibernate.Users;
import hibernate.UsersStatus;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.http.HttpResponse;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Util;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

/**
 *
 * @author pneth
 */
@WebServlet(name = "changeStatus", urlPatterns = {"/changeStatus"})
public class changeStatus extends HttpServlet {

    private static final int ACTIVE_STATUS = 1;
    private static final int DEACTIVE_STATUS = 2;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        
        responseObject.addProperty("status", false);
        
        String userId = request.getParameter("uid");
        
        if (userId.isEmpty()) {
            
            responseObject.addProperty("message", "Please select a user");
            
        }else if(!Util.isInteger(userId)){
            
            responseObject.addProperty("message", "Invalid User");
            
        }else{
            
            Admin admin = (Admin) request.getSession().getAttribute("admin"); //get admin from session

            if (admin == null) {

                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);//signin again

            }else{

                //admin in
                SessionFactory sf = HibernateUtil.getSessionFactory();
                Session s = sf.openSession();

                Users users = (Users) s.get(Users.class,Integer.parseInt(userId)); //check the user from primary key search

                if (users == null) {
                    
                    responseObject.addProperty("message", "No user found!");
                    
                }else{
                    
                    //check the user status
                    if (users.getUsersStatus().getId() == changeStatus.ACTIVE_STATUS) {
                        
                        //if status is equals to the active status
                        
                        UsersStatus deactiveStatus = (UsersStatus) s.get(UsersStatus.class, changeStatus.DEACTIVE_STATUS); //get the deactibe status
                        
                        users.setUsersStatus(deactiveStatus); //set the user status is deactive
                        responseObject.addProperty("message", "1");//User Status Updated Successfully
                        
                    }else{
                        
                        UsersStatus activeStatus = (UsersStatus) s.get(UsersStatus.class, changeStatus.ACTIVE_STATUS); //get the active status
                        
                        users.setUsersStatus(activeStatus); // set the user status is active
                        responseObject.addProperty("message", "1");//User Status Updated Successfully
                    }
                    
                    s.merge(users); //update the user
                    s.beginTransaction().commit();                    
                    
                    responseObject.addProperty("status", true);
                }
                
                s.close();
                
            }            
            
        }

        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));
        
    }    

}
