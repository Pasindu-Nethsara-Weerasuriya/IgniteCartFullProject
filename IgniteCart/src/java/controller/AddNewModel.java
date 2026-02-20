/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Brand;
import hibernate.HibernateUtil;
import hibernate.Model;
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
@WebServlet(name = "AddNewModel", urlPatterns = {"/AddNewModel"})
public class AddNewModel extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        Gson gson = new Gson();
        JsonObject modelObj = gson.fromJson(request.getReader(), JsonObject.class);
        JsonObject responseObject = new JsonObject();
        
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session s = sf.openSession();
        
        responseObject.addProperty("status", false);
        
        String model = modelObj.get("NewModel").getAsString();
        String SelectedBrandId = modelObj.get("selectedbrand").getAsString();
        
        if (model.isEmpty()) {
            
            responseObject.addProperty("message", "Please insert new model");
            
        }else if(model.length() > 45 && model.length() < 2){
            
            responseObject.addProperty("message", "Model must be between 2 - 45 characters");
                                    
        }else if(Integer.parseInt(SelectedBrandId) == 0){
            
            responseObject.addProperty("message", "Please select a product brand to add new model");
            
        }else if(!Util.isInteger(SelectedBrandId)){
            
            responseObject.addProperty("message", "Invalid Brand");
            
        }else{
            
            //check if the selected brand is in our brand table
            Brand brand = (Brand) s.get(Brand.class, Integer.valueOf(SelectedBrandId));
            
            if (brand == null) {
                
                responseObject.addProperty("messaege", "Please select valid brand for add new model");
                
            }else{
                
                //search the model in teh database
                Criteria c1 = s.createCriteria(Model.class);
                c1.add(Restrictions.ilike("model_name", model));
                
                if (!c1.list().isEmpty()) {
                    
                    responseObject.addProperty("message", "This model is already added");
                    
                }else{
                    
                    Model model1 = new Model();
                    model1.setModel_name(model);
                    model1.setBrand(brand);
                    
                    s.save(model1);
                    s.beginTransaction().commit();
                 
                    responseObject.addProperty("status", true);
                    
                }
                
            }
            
        }
        
        s.close();
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));
        
        
    }  

}
