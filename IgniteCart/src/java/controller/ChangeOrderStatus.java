/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import hibernate.Admin;
import hibernate.HibernateUtil;
import hibernate.Orders;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Array;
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
@WebServlet(name = "ChangeOrderStatus", urlPatterns = {"/ChangeOrderStatus"})
public class ChangeOrderStatus extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();
        JsonObject statusData = gson.fromJson(request.getReader(), JsonObject.class);

        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        String orderId = statusData.get("orderId").getAsString();
        //JsonArray orderId = statusData.get("orderId").getAsJsonArray();
        String Status = statusData.get("orderStatus").getAsString();

        System.out.println(orderId);
        System.out.println(Status);

        //check the fileds
        if(!Util.isInteger(orderId)){
            
            responseObject.addProperty("message", "Invalid Order");
        
        }else if (orderId.isEmpty()) {

            responseObject.addProperty("message", "Please select order");

        } else if (!Util.isInteger(Status)) {

            responseObject.addProperty("message", "invalid order status");

        } else if (Status.isEmpty()) {

            responseObject.addProperty("message", "Please select a order status");

        } else {

            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();

            hibernate.OrderStatus orderStatus = (hibernate.OrderStatus) s.get(hibernate.OrderStatus.class, Integer.parseInt(Status)); //check the order status table is this id is correct

            if (orderStatus == null) {

                responseObject.addProperty("message", "Invalid Order Status");

            } else {

                Orders orders = (Orders) s.get(Orders.class, Integer.parseInt(orderId)); //check the order table

                if (orders == null) {

                    responseObject.addProperty("message", "Invalid Order Id");

                } else {

                    Admin admin = (Admin) request.getSession().getAttribute("admin"); //chek the admin

                    if (admin == null) {

                        responseObject.addProperty("message", "Please login to update Order Status");

                    } else {
                        //if all are correct update the order status

                        orders.setOrderStatus(orderStatus);
                        s.merge(orders);
                        s.beginTransaction().commit();

                        responseObject.addProperty("message", "1"); //Order Status Updated

                    }

                }

            }

            //status true
            responseObject.addProperty("status", true);
            s.close();

        }

        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));

    }

}
