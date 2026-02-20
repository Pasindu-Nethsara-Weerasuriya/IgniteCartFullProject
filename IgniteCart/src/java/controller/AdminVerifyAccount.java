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
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pneth
 */
@WebServlet(name = "AdminVerifyAccount", urlPatterns = {"/AdminVerifyAccount"})
public class AdminVerifyAccount extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        HttpSession session = request.getSession();

        //chek if the session is null
        if (session.getAttribute("email") == null) {

            responseObject.addProperty("message", "1");//signin again

        } else {

            //if session isn't null get the admin email from session
            String admail = session.getAttribute("email").toString();
            //System.out.println(admail);

            JsonObject verificationObj = gson.fromJson(request.getReader(), JsonObject.class);

            String vcode = verificationObj.get("Vcode").getAsString();

            //System.out.println(vcode);
            //create sessionfactory
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();

            //create criteria search for admin class
            Criteria c1 = s.createCriteria(Admin.class);

            //check the email address and verification code from our database
            c1.add(Restrictions.eq("email", admail));
            c1.add(Restrictions.eq("verification_code", vcode));

            if (!c1.list().isEmpty()) {

                // if the data is in get the admin detais and set verification code is verified
                Admin admin = (Admin) c1.list().get(0);

                admin.setVerification_code("Verified");

                s.update(admin);
                s.beginTransaction().commit();

                //set values to session
                session.setAttribute("admin", admin);
                responseObject.addProperty("status", true);
                responseObject.addProperty("message", "2");//verified account

            } else {

                responseObject.addProperty("message", "3");//invalid credentials

            }

            s.close();

        }

        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));

    }

}
