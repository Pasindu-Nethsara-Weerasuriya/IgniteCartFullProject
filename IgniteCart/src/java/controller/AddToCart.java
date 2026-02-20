/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Cart;
import hibernate.HibernateUtil;
import hibernate.Product;
import hibernate.Users;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pneth
 */
@WebServlet(name = "AddToCart", urlPatterns = {"/AddToCart"})
public class AddToCart extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String prId = request.getParameter("prId");
        String qty = request.getParameter("qty");

        //System.out.println(prId);
        //System.out.println(qty);
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session s = sf.openSession();

        if (!Util.isInteger(prId)) {

            responseObject.addProperty("message", "6");
            //System.out.println("Session has no user");

        } else if (!Util.isInteger(qty)) {

            responseObject.addProperty("message", "7");

        } else {

            //get the session for get user details
            Users users = (Users) request.getSession().getAttribute("user");

            if (users == null) {

                responseObject.addProperty("message", "1");
                //System.out.println("user mising");

            } else {

                //primary key search for product
                Product product = (Product) s.get(Product.class, Integer.valueOf(prId));

                if (product == null) {
                    //if the table hasn't the product
                    responseObject.addProperty("message", "5");
                    //System.out.println("invalid product");

                } else {

                    Criteria c1 = s.createCriteria(Cart.class);
                    c1.add(Restrictions.eq("product", product));

                    if (c1.list().isEmpty()) {

                        //check if the product qty is grater than our request qty
                        if (Integer.parseInt(qty) <= product.getQty()) {
                            
                            //System.out.println("Add ready");
                            Cart cart = new Cart();

                            cart.setProduct(product);
                            cart.setQty(Integer.parseInt(qty));
                            cart.setUsers(users);

                            s.save(cart);
                            s.beginTransaction().commit();

                            responseObject.addProperty("message", "2");//successfully added

                        }else{
                            
                            responseObject.addProperty("message", "4");//insufficent qty
                            
                        }

                    } else {

                        //if the already exists the same product qty will be updated
                        Cart cart = (Cart) c1.uniqueResult();//get the unique resultset form cart

                        //add the qty to same product
                        int newQty = cart.getQty() + Integer.parseInt(qty);

                        if (newQty <= product.getQty()) {

                            cart.setQty(newQty);
                            s.update(cart);
                            s.beginTransaction().commit();

                            responseObject.addProperty("message", "3");//succesfully updated

                        } else {

                            responseObject.addProperty("message", "4");//insufficent qty

                        }

                    }

                }

            }

        }

        responseObject.addProperty("status", true);

        s.close();

        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));

    }

}
