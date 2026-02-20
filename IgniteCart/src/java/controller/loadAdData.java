/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.City;
import hibernate.District;
import hibernate.HibernateUtil;
import hibernate.Province;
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
@WebServlet(name = "loadAdData", urlPatterns = {"/loadAdData"})
public class loadAdData extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        //create session factory
        SessionFactory sf = HibernateUtil.getSessionFactory();                
        
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        
        Session s = sf.openSession();

        //for city
        Criteria c1 = s.createCriteria(City.class);
        List<City> CityList = c1.list();
        
        //for city
        
        //for dictrict
        
        Criteria c2 = s.createCriteria(District.class);
        List<District> DistrictList = c2.list();

        
        // for district
        
        //for Province
        
        Criteria c3 = s.createCriteria(Province.class);
        List<Province> ProvinceList = c3.list();
        
        // for Province

        Gson gson = new Gson();
        
        responseObject.add("cityList", gson.toJsonTree(CityList));
        responseObject.add("districtList", gson.toJsonTree(DistrictList));
        responseObject.add("provinceList", gson.toJsonTree(ProvinceList));
        
        //System.out.println(responseObject);
        
        responseObject.addProperty("status", true);
        
        s.close();
        
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));

    }

}
