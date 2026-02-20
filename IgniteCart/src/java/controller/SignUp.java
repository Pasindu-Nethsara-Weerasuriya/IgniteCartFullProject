/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.HibernateUtil;
import hibernate.Users;
import hibernate.UsersStatus;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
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
@WebServlet(name = "SignUp", urlPatterns = {"/SignUp"})
public class SignUp extends HttpServlet {

    private static final int ACTIVESTATUS = 1;
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();

        //get the raw string data from request.getReader() and convert that json data to json object usign gson
        
        JsonObject user = gson.fromJson(request.getReader(), JsonObject.class);

        // ger data from request
        String firstName = user.get("firstName").getAsString();
        String lastName = user.get("lastName").getAsString();
        final String email = user.get("email").getAsString();
        String password = user.get("password").getAsString();
        String mobile = user.get("mobile").getAsString();

        JsonObject responseobject = new JsonObject();

        responseobject.addProperty("status", false);

        if (firstName.isEmpty()) {

            responseobject.addProperty("message", "First Name cannot be empty");

        } else if (lastName.isEmpty()) {

            responseobject.addProperty("message", "Last Name cannot be empty");

        } else if (email.isEmpty()) {

            responseobject.addProperty("message", "Email cannot be empty");

        } else if (!Util.isEmailValid(email)) {

            responseobject.addProperty("message", "Please enter a valid email address");

        } else if (password.isEmpty()) {

            responseobject.addProperty("message", "Password cannot be empty");

        } else if (!Util.isPasswordValid(password)) {

            responseobject.addProperty("message", "The password must contains at atleast uppercase, lowercase,number,special character and to be minimum eight characters long!");

        } else if (mobile.isEmpty()) {

            responseobject.addProperty("message", "Mobile Number cannot be empty");

        }else if (mobile.length() !=10) {

            responseobject.addProperty("message", "invalid mobile number length,mobile number should be 10 characters");

        } else {

            SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

            Session s = sessionFactory.openSession();

            Criteria c = s.createCriteria(Users.class);

            c.add(Restrictions.eq("email", email));
            c.add(Restrictions.eq("mobile", mobile));

            if (!c.list().isEmpty()) {

                responseobject.addProperty("message", "User already registerd");

            } else {

                UsersStatus usersStatus = (UsersStatus) s.get(UsersStatus.class, SignUp.ACTIVESTATUS);
                
                //create user object to save data
                Users u = new Users();

                u.setFname(firstName);
                u.setLname(lastName);
                u.setEmail(email);
                u.setPassword(password);
                u.setMobile(mobile);

                //generate verification code
                final String verification = Util.generateCode();

                u.setVerification_code(verification);
                u.setJoined_date(new Date());
                u.setUsersStatus(usersStatus);

                s.save(u);

                s.beginTransaction().commit();

                new Thread(new Runnable() {
                    @Override
                    public void run() {

                        Mail.sendMail(email, "IgniteCart Verification Code", "<h1>" + verification + "</h1>");

                    }
                }).start();
                
                //create session and store user data
                
                HttpSession session = request.getSession();
                
                session.setAttribute("email", email);
                
                responseobject.addProperty("status", true);
                responseobject.addProperty("message", "1");//Registration Success !

            }
            
            s.close();

        }
        
        String responseText = gson.toJson(responseobject);
        
        response.setContentType("application/json");
        response.getWriter().write(responseText);

    }

}
