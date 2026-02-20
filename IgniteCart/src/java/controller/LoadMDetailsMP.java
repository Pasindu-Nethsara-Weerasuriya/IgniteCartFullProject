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
import hibernate.Product;
import hibernate.Quality;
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
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pneth
 */
@WebServlet(name = "LoadMDetailsMP", urlPatterns = {"/LoadMDetailsMP"})
public class LoadMDetailsMP extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        Gson gson = new Gson();
        
        JsonObject responseObject = new JsonObject();
        
        responseObject.addProperty("status", false);
        
        //load color,brand,category,quality
        
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session s = sf.openSession();
        
        //get the category
        Criteria c1 = s.createCriteria(Category.class);
        List<Category> categoryList = c1.list();
        
        //get brand        
        Criteria c2  = s.createCriteria(Brand.class);
        List<Brand> brandList = c2.list();
        
        //get Quality
        
        Criteria c3 = s.createCriteria(Quality.class);
        List<Quality> qualityList = c3.list();
        
        //get Color
        
        Criteria c4 = s.createCriteria(Color.class);
        List<Color> colorList = c4.list();

        Status status = (Status) s.get(Status.class, 1);
        Criteria c5 = s.createCriteria(Product.class);
        c5.addOrder(Order.desc("id"));
        
        c5.add(Restrictions.eq("status", status));
        
        responseObject.addProperty("allProductCount", c5.list().size());
        
        c5.setFirstResult(0);
        
        c5.setMaxResults(6);
        
        List<Product> productList = c5.list();
        
        for(Product product : productList){
            
            product.setAdmin(null);
            
        }
        
        responseObject.add("categoryList", gson.toJsonTree(categoryList));
        responseObject.add("brandList", gson.toJsonTree(brandList));
        responseObject.add("qualityList", gson.toJsonTree(qualityList));
        responseObject.add("colorList", gson.toJsonTree(colorList));
        responseObject.add("productList", gson.toJsonTree(productList));
        
        responseObject.addProperty("status", true);
        
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));
        
    }   

}
