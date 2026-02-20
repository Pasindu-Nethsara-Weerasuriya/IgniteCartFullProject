/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.HibernateUtil;
import hibernate.OrderItem;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;

/**
 *
 * @author pneth
 */
@WebServlet(name = "SalesData", urlPatterns = {"/SalesData"})
public class SalesData extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        SessionFactory sf = HibernateUtil.getSessionFactory();

        Session s = sf.openSession();

        Criteria c = s.createCriteria(OrderItem.class);

        if (c.list().isEmpty()) {

            responseObject.addProperty("message", "No products sales yet");

        } else {

            ProjectionList projList = Projections.projectionList();

            projList.add(Projections.groupProperty("product"));

            projList.add(Projections.sum("or_item_qty"));

            c.setProjection(projList);

            List<Object[]> results = c.list();

            List<String> productNames = new ArrayList<>();

            List<Long> soldCounts = new ArrayList<>();

            for (Object[] row : results) {

                hibernate.Product product = (hibernate.Product) row[0];
                
                productNames.add(product.getTitle());
                
                soldCounts.add((Long) row[1]);

            }

            responseObject.add("labels", gson.toJsonTree(productNames));
            responseObject.add("data", gson.toJsonTree(soldCounts));

            responseObject.addProperty("status", true);
        }

        s.close();

        response.setContentType("application/json");
        response.getWriter().write(responseObject.toString());

    }

}
