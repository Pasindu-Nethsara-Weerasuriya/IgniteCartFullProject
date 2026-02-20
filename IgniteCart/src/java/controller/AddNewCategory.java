/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Category;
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
@WebServlet(name = "AddNewCategory", urlPatterns = {"/AddNewCategory"})
public class AddNewCategory extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        JsonObject categoryObj = gson.fromJson(request.getReader(), JsonObject.class);
        
        String NewCategory = categoryObj.get("Category").getAsString();
        
        if (NewCategory.isEmpty()) {
            
            responseObject.addProperty("message", "New Category can't be empty");
            
        }else if(NewCategory.length() > 45 && NewCategory.length() < 2){
            
            responseObject.addProperty("message", "Category must be between 2 - 45 characters");
            
        }else{
            
            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();
            
            //criteria search for see the data is same
            
            Criteria c = s.createCriteria(Category.class);
            
            c.add(Restrictions.ilike("cat_name", NewCategory));
            
            if (!c.list().isEmpty()) {
                
                responseObject.addProperty("message", "Allready added that category");
                
                //System.out.println("allready add");
                
            }else{
               
                Category category = new Category();
                
                category.setCat_name(NewCategory);
                
                s.save(category);
                s.beginTransaction().commit();
                responseObject.addProperty("status", true);
                
            }
            
            s.close();
            
        }
        
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));
        
    }   

}
