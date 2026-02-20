/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.HibernateUtil;
import hibernate.Product;
import hibernate.Status;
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
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pneth
 */
@WebServlet(name = "loadAllProducts", urlPatterns = {"/loadAllProducts"})
public class loadAllProducts extends HttpServlet {

    private static final int AVAILABLE_PRODUCTS = 1;
    private static final int NOTAVAILABLE_PRODUCTS = 1;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();

        JsonObject responseObject = new JsonObject();

        responseObject.addProperty("status", false);

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session s = sf.openSession();

        //critearia search for product class
        Criteria c1 = s.createCriteria(Product.class);
        //primary key search for status table for status
        Status status = (Status) s.get(Status.class, loadAllProducts.AVAILABLE_PRODUCTS);//get teh available product status
        
        c1.add(Restrictions.eq("status", status)); //get the products where status is equal to the available status

        //check the products are empty or not
        if (c1.list().isEmpty()) {
            //if empty
            responseObject.addProperty("message", "No Products Yet");

        } else {
            //if products in            
            c1.setMaxResults(9);

            List<Product> productList = c1.list();
            
            for(Product product : productList){
                
                product.setAdmin(null);
                product.setDatetime_added(null);
                product.setCategory(null);
                product.setModel(null);
                product.setReturn_policy(null);
                product.setWarranty(null);
                product.setDescription(null);
                product.setDiscount_precentage(null);
                
            }
            
            //ser product list to the response
            responseObject.add("productsList", gson.toJsonTree(productList));
            
            responseObject.addProperty("status", true);

        }
        
        s.close();
        
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));

    }

}
