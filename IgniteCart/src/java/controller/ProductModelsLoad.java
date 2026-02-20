/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Brand;
import hibernate.Category;
import hibernate.Color;
import hibernate.HibernateUtil;
import hibernate.Model;
import hibernate.Quality;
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

/**
 *
 * @author pneth
 */
@WebServlet(name = "ProductModelsLoad", urlPatterns = {"/ProductModelsLoad"})
public class ProductModelsLoad extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {                

        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        
        responseObject.addProperty("status", false);
        
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session s = sf.openSession();
        
        //category list for get categories
        Criteria c1 = s.createCriteria(Category.class);
        List<Category> categotyList = c1.list();
        
        //brand list for get brands        
        Criteria c2 = s.createCriteria(Brand.class);
        List<Brand> brandList = c2.list();
        
        //model list for get models
        Criteria c3 = s.createCriteria(Model.class);
        List<Model> modelList = c3.list();
        
        //quality list for get quality        
        //Criteria c4 = s.createCriteria(Quality.class);
        //List<Quality> QualityList = c4.list();
        
        //get color list for color
        Criteria c5 =s.createCriteria(Color.class);
        List<Color> colorList = c5.list();
        
        responseObject.add("categoryList", gson.toJsonTree(categotyList));
        responseObject.add("colorList", gson.toJsonTree(colorList));
        responseObject.add("brandList", gson.toJsonTree(brandList));
        responseObject.add("modelList", gson.toJsonTree(modelList));
        
        //set status true
        responseObject.addProperty("status", true);
        
        //send data to
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));
        
    }  

}
