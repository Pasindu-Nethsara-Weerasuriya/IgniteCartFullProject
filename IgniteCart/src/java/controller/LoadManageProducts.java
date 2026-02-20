/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Admin;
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
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

/**
 *
 * @author pneth
 */
@WebServlet(name = "LoadManageProducts", urlPatterns = {"/LoadManageProducts"})
public class LoadManageProducts extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        
        responseObject.addProperty("status", false);
        
        Admin admin = (Admin) request.getSession().getAttribute("admin");
        
        if (admin == null) {
            
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);//please login to account
            
        }else{
            //if admin is log
            
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();
            
            Criteria c1 = s.createCriteria(Product.class);//get the products through criteria search in product
            
            if (c1.list().isEmpty()) {
                //if the products are empty
                
                responseObject.addProperty("message", "1");//please add products to manage status,(redirect to teh add product)
                
            }else{
                //if the list is not empty
                
                List<Product> productList = c1.list(); //assign the products to the list name productList
                
                for(Product product : productList){
                    
                    //set the unweanted details null
                    product.setAdmin(null);
                    product.setReturn_policy(null);
                    product.setDiscount_precentage(null);
                    product.setColor(null);
                    product.setDescription(null);
                    product.setDiscount_precentage(null);
                    product.setReturn_policy(null);            
                    
                }
                
                responseObject.add("productsList", gson.toJsonTree(productList));
                
            }
            
            s.close();
            
            responseObject.addProperty("status", true);
            
        }
        
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));
        
    }

    //for product update
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    
        Gson gson = new Gson();
        JsonObject statusDataObj = gson.fromJson(request.getReader(), JsonObject.class);
        
        JsonObject responseObject = new JsonObject();        
        responseObject.addProperty("status", false);
        
        String ProductId = statusDataObj.get("productId").getAsString();
        String Status = statusDataObj.get("status").getAsString();
        
        if (ProductId.isEmpty()) {
            
            responseObject.addProperty("message", "Please select Product");
            
        }else if(!Util.isInteger(ProductId)){
            
            responseObject.addProperty("message", "Invalid Product");
            
        }else if(Status.isEmpty()){ 
            
            responseObject.addProperty("message", "Please select status");
            
        }else if(!Util.isInteger(Status)){
            
            responseObject.addProperty("message", "Invalid Status");
            
        }else{
            
            //get the admin from session
            Admin admin = (Admin) request.getSession().getAttribute("admin");
            
            if (admin == null) {
                
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);//please login before change status
                
            }else{                
                //if admin log
                
                SessionFactory sf = HibernateUtil.getSessionFactory();
                Session s = sf.openSession();
                
                Status status = (Status) s.get(Status.class, Integer.parseInt(Status)); //check the status using primary key search
                
                if (status == null) {
                    // if status null
                    
                    responseObject.addProperty("message", "No Status Found,Please Try Again Later");
                    
                }else{
                    
                    Product product = (Product) s.get(Product.class, Integer.parseInt(ProductId));//checl the product
                    
                    if (product == null) {
                        //is product is null
                        
                        responseObject.addProperty("message", "No Product Found, Please Try Again Later");
                        
                    }else{
                        
                        if (product.getStatus().equals(status)) {//check if the product status is already same as the request status
                        
                            responseObject.addProperty("message", "Already in the selected status, Please change status and try to update");//Already in the selected status, Please change status and try to update
                            
                        }else{
                            //if the status os different
                            
                           product.setStatus(status); //update the product status to the new status
                           s.merge(product);
                           s.beginTransaction().commit();
                           
                           responseObject.addProperty("message", "1");//Successfully change the product status
                            
                        }
                        
                    }
                    
                }
                
                s.close();
                
            }
            
            responseObject.addProperty("status", true);
            
        }
        
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));
        
    }        
    
}
