/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.HibernateUtil;
import hibernate.Users;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pneth
 */
@WebServlet(name = "VerifyAccount", urlPatterns = {"/VerifyAccount"})
public class VerifyAccount extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        Gson gson = new Gson();
        
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        // get session
        
        HttpSession session = request.getSession();
        
        if (session.getAttribute("email") == null) {
            
            responseObject.addProperty("message", "1");
            
        }else{
            
            //get email from session
            String email = session.getAttribute("email").toString();
            
            //create json object for verification code            
            JsonObject verifyAccountObject = gson.fromJson(request.getReader(), JsonObject.class);
            String vcode = verifyAccountObject.get("verificationCode").getAsString();
            
            //create session factory
            SessionFactory sf = HibernateUtil.getSessionFactory();            
            Session s = sf.openSession();
            
            //create criteria for search the users details
            Criteria c = s.createCriteria(Users.class);
            
            //create restrictions
            Criterion crt1 = Restrictions.eq("email", email);
            Criterion crt2 = Restrictions.eq("verification_code", vcode);
            
            //create search
            c.add(crt1);
            c.add(crt2);
            
            if(c.list().isEmpty()){
                
                responseObject.addProperty("message", "invalid Details");
                
            }else{
                
                Users u = (Users) c.list().get(0);
                
                u.setVerification_code("Verified");
                                
                s.update(u);
                s.beginTransaction().commit();
                
                //set user to session
                session.setAttribute("user", u);
                
                responseObject.addProperty("status", true);
                responseObject.addProperty("message", "Account Veriied!");
                
            }
            
            s.close();
            
        }
        
        String responseText = gson.toJson(responseObject);
        response.setContentType("application/json");
        response.getWriter().write(responseText);

    }   
    
}
