/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Address;
import hibernate.City;
import hibernate.District;
import hibernate.HibernateUtil;
import hibernate.Province;
import hibernate.Users;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.List;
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
@WebServlet(name = "LoadUserData", urlPatterns = {"/LoadUserData"})
public class LoadUserData extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        //get the session form user request
        HttpSession session = request.getSession();

        JsonObject responseObject = new JsonObject();

        responseObject.addProperty("status", false);

        if (session != null && session.getAttribute("user") != null) {

            Users users = (Users) session.getAttribute("user"); // get data from user same as oue session user

            responseObject.addProperty("fname", users.getFname());
            responseObject.addProperty("lname", users.getLname());
            responseObject.addProperty("email", users.getEmail());
            responseObject.addProperty("password", users.getPassword());
            responseObject.addProperty("mobile", users.getMobile());

            String joinedDate = new SimpleDateFormat("MMM-yyyy").format(users.getJoined_date());
            responseObject.addProperty("registeredDate", joinedDate);

            Gson gson = new Gson();
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();

            Criteria c = s.createCriteria(Address.class);

            c.add(Restrictions.eq("users", users)); // get the details from user in address hibernate and check if it euqls to the users

            if (!c.list().isEmpty()) {

                // get data form address table
                List<Address> AddressList = c.list();

                Address address = AddressList.get(0);
                
                //get city from address
                City city = address.getCity();
                
                //get district from city
                District district = city.getDistrict();
                
                //get province from district
                Province province = district.getProvince();
                
                //add data to response object
                responseObject.addProperty("province",gson.toJson(province));
                responseObject.addProperty("district", gson.toJson(district));
                responseObject.add("addressList", gson.toJsonTree(AddressList));

            }

            //System.out.println(responseObject);                                
            responseObject.addProperty("status", true);
            response.setContentType("application/json");
            response.getWriter().write(gson.toJson(responseObject));
        }

    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();

        //get data from request
        JsonObject userData = gson.fromJson(request.getReader(), JsonObject.class);

        //create response object
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        //System.out.println(userData.get("fname").getAsString());
        //System.out.println(userData.get("lname").getAsString());
        //System.out.println(userData.get("province").getAsInt());
        //System.out.println(userData.get("district").getAsInt());
        //System.out.println(userData.get("city").getAsInt());
        String fname = userData.get("fname").getAsString();
        String lname = userData.get("lname").getAsString();
        String email = userData.get("email").getAsString();
        String mobile = userData.get("mobile").getAsString();
        String lineOne = userData.get("line1").getAsString();
        String lineTwo = userData.get("line2").getAsString();
        int province = userData.get("province").getAsInt();
        int district = userData.get("district").getAsInt();
        int cityId = userData.get("city").getAsInt();
        String postalCode = userData.get("postalcode").getAsString();

        if (fname.isEmpty()) {

            responseObject.addProperty("message", "Please enter first name");

        } else if (lname.isEmpty()) {

            responseObject.addProperty("message", "Please enter last name");

        } else if (email.isEmpty()) {

            responseObject.addProperty("message", "Please enter last name");

        } else if (!Util.isEmailValid(email)) {

            responseObject.addProperty("message", "Please enter a valid email address");

        } else if (mobile.isEmpty()) {

            responseObject.addProperty("message", "Please enter mobile number");

        } else if (!Util.isValidMobileNumber(mobile)) {

            responseObject.addProperty("message", "Please enter a valid mobile number, mobile number length has to be 10");

        } else if (lineOne.isEmpty()) {

            responseObject.addProperty("message", "Please enter address line one");

        } else if (lineTwo.isEmpty()) {

            responseObject.addProperty("message", "Please enter address line two");

        } else if (province == 0) {

            responseObject.addProperty("message", "Please select a province");

        } else if (district == 0) {

            responseObject.addProperty("message", "Please select a district");

        } else if (cityId == 0) {

            responseObject.addProperty("message", "Please select a city");

        } else if (postalCode.isEmpty()) {

            responseObject.addProperty("message", "Please enter postal code");

        } else if (!Util.isPostalCodeValid(postalCode)) {

            responseObject.addProperty("message", "Please enter a valid postal code");

        } else {

            HttpSession session = request.getSession();

            if (session != null && session.getAttribute("user") != null) {

                Users users = (Users) session.getAttribute("user"); // get data form user

                SessionFactory sf = HibernateUtil.getSessionFactory();

                Session s = sf.openSession();

                Criteria c1 = s.createCriteria(Users.class);

                c1.add(Restrictions.eq("email", users.getEmail()));

                if (!c1.list().isEmpty()) {

                    //update data to user
                    Users users1 = (Users) c1.list().get(0);

                    users1.setFname(fname);
                    users1.setLname(lname);
                    users1.setEmail(email);
                    users1.setMobile(mobile);

                    City city = (City) s.load(City.class, cityId); // primary key search(search the city from city table)


                    Criteria c2 = s.createCriteria(Address.class);

                    //c2.add(Restrictions.and(Restrictions.eq("line1", lineOne), Restrictions.eq("line2", lineTwo)));
                    c2.add(Restrictions.eq("users", users));
                    
                    Address address = new Address();
                    
                    if (!c2.list().isEmpty()) {

                        // if user is trying to update using same data this is to update thye table
                        Address address1 = (Address) c2.list().get(0);
                        
                        address1.setLine1(lineOne);
                        address1.setLine2(lineTwo);
                        address1.setCity(city);
                        address1.setPostal_code(postalCode);
                        
                        s.merge(address1);
                        s.beginTransaction().commit();
                        
                        responseObject.addProperty("message", "2");//Address update successfully
                        
                    } else {

                        address.setLine1(lineOne);
                        address.setLine2(lineTwo);
                        address.setCity(city);
                        address.setPostal_code(postalCode);
                        address.setUsers(users1);

                        //set user1 in the session
                        session.setAttribute("user", users1);
                        //set user1 in the session
                        s.merge(users1);
                        s.save(address);
                        s.beginTransaction().commit();

                        responseObject.addProperty("message", "1");//user profile is update

                    }
                    s.close();
                    responseObject.addProperty("status", true);

                }

            }

        }

        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));

    }

}
