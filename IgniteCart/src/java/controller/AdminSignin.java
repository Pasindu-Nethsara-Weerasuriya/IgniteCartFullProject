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
import model.Mail;
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pneth
 */
@WebServlet(name = "AdminSignin", urlPatterns = {"/AdminSignin"})
public class AdminSignin extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();
        JsonObject adminSign = gson.fromJson(request.getReader(), JsonObject.class);

        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        final String ademail = adminSign.get("Email").getAsString();
        String adpassword = adminSign.get("Password").getAsString();

        //System.out.println(ademail);
        //System.out.println(adpassword);
        if (ademail.isEmpty()) {

            responseObject.addProperty("message", "1");

        } else if (!Util.isEmailValid(ademail)) {

            responseObject.addProperty("message", "2");

        } else if (adpassword.isEmpty()) {

            responseObject.addProperty("message", "3");

        } else if (adpassword.length() > 10 || adpassword.length() < 3) {

            responseObject.addProperty("message", "4");

        } else {

            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();

            //check the email and password are same in our admin tale in database
            Criteria c1 = s.createCriteria(Admin.class);
            c1.add(Restrictions.and(Restrictions.eq("email", ademail), Restrictions.eq("password", adpassword)));

            if (!c1.list().isEmpty()) {

                final String Verification = Util.generateCode();
                Admin admin = (Admin) c1.list().get(0);
                admin.setVerification_code(Verification);

                s.merge(admin);
                s.beginTransaction().commit();

                new Thread(new Runnable() {
                    @Override
                    public void run() {

                        Mail.sendMail(ademail, "IgniteCart Verification Code", "<h1>" + Verification + "</h1>");

                    }
                }).start();
                
                //System.out.println(admin.getEmail());
                //System.out.println(admin.getPassword());
                HttpSession session = request.getSession();

                session.setAttribute("email", ademail);

                responseObject.addProperty("message", "Success");
                responseObject.addProperty("status", true);

            } else {

                responseObject.addProperty("message", "5");

            }

            s.close();

        }

        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));

    }

}
