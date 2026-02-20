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
@WebServlet(name = "LoaduserDataManage", urlPatterns = {"/LoaduserDataManage"})
public class LoaduserDataManage extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        Admin admin = (Admin) request.getSession().getAttribute("admin");//check if the admin is log

        if (admin == null) {

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);//please login

        } else {

            //if admin is in
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();

            //criteria search for user table
            Criteria c1 = s.createCriteria(Users.class);

            if (c1.list().isEmpty()) {

                responseObject.addProperty("message", "No Users registerd");

            } else {

                List<Users> userseList = c1.list();

                for (Users users : userseList) {

                    users.setPassword(null);
                    users.setMobile(null);
                    users.setVerification_code(null);                   
                    
                }
                
                responseObject.add("usersDataList", gson.toJsonTree(userseList));

            }
            
            s.close();
            
            responseObject.addProperty("status", true);

        }
        
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));

    }

}
