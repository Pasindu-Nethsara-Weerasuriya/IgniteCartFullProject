/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Brand;
import hibernate.HibernateUtil;
import java.io.IOException;
import java.io.PrintWriter;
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
@WebServlet(name = "AddNewBrand", urlPatterns = {"/AddNewBrand"})
public class AddNewBrand extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        JsonObject brandObj = gson.fromJson(request.getReader(), JsonObject.class);
        responseObject.addProperty("status", false);
        
        String NewBrand = brandObj.get("Brand").getAsString();
        
        if (NewBrand.isEmpty()) {
            
            responseObject.addProperty("message", "Please insert a product Brand");
            
        }else if(NewBrand.length() > 45 && NewBrand.length() < 2){
            
            responseObject.addProperty("message", "Brand must be between 2 - 45 characters");
            
        }else{
            
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();
            
            Criteria c1 = s.createCriteria(Brand.class);
            c1.add(Restrictions.ilike("brand_name", NewBrand));
            
            if (!c1.list().isEmpty()) {
                
                responseObject.addProperty("message", "Allready added that brand");
                
            }else{
                
                Brand brand = new Brand();
                
                brand.setBrand_name(NewBrand);
                
                s.save(brand);
                s.beginTransaction().commit();
                
                responseObject.addProperty("status", true);
                
            }
            
            s.close();
            
        }
        
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));
        
    }    

}
