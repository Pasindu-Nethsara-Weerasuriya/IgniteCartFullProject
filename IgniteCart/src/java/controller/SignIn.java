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
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pneth
 */
@WebServlet(name = "SignIn", urlPatterns = {"/SignIn"})
public class SignIn extends HttpServlet {

    private static final int ACTIVE_STATUS = 1;
    private static final int DEACTIVE_STATUS = 2;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();
        JsonObject signIn = gson.fromJson(request.getReader(), JsonObject.class);

        //create a response object
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        String Email = signIn.get("Email").getAsString();

        String Password = signIn.get("Password").getAsString();

        if (Email.isEmpty()) {

            responseObject.addProperty("message", "Email Cannot be empty");

        } else if (!Util.isEmailValid(Email)) {

            responseObject.addProperty("message", "Invalid Email address");

        } else if (Password.isEmpty()) {

            responseObject.addProperty("message", "Password cannot be empty");

        } else {

            //create session factory
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();

            //search data from database if our data is true
            Criteria c = s.createCriteria(Users.class);

            Criterion crt1 = Restrictions.eq("email", Email);

            Criterion crt2 = Restrictions.eq("password", Password);

            c.add(crt1);
            c.add(crt2);

            if (c.list().isEmpty()) {

                responseObject.addProperty("message", "Invalid Credentials");

            } else {

                Users users = (Users) c.list().get(0);

                //set response true because user is found
                responseObject.addProperty("status", true);

                HttpSession session = request.getSession();

                if (!users.getVerification_code().equals("Verified")) {

                    responseObject.addProperty("message", "1"); //re direct to the verified account page

                } else {

                    if (users.getUsersStatus().getId() == SignIn.ACTIVE_STATUS) {

                        session.setAttribute("user", users);
                        responseObject.addProperty("message", "2");

                    } else {

                        responseObject.addProperty("message", "3");

                    }

                    responseObject.addProperty("status", true);

                }

            }

            s.close();

        }

        String responseText = gson.toJson(responseObject);

        response.setContentType("application/json");
        response.getWriter().write(responseText);

    }

}
