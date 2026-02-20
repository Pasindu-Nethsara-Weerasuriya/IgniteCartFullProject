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
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pneth
 */
@WebServlet(name = "SortProduct", urlPatterns = {"/SortProduct"})
public class SortProduct extends HttpServlet {

    private static final int MAX_RESULT = 6;

    private static final int AVAILABLE_ID = 1;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        JsonObject sortObj = gson.fromJson(request.getReader(), JsonObject.class);

        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session s = sf.openSession();

        //get the product table
        Criteria c1 = s.createCriteria(Product.class);

        //-------------------category sort-----------------
        if (sortObj.has("categoryId")) {

            //get the category
            int categoryId = sortObj.get("categoryId").getAsInt();

            if (categoryId > 0) {

                Criteria c2 = s.createCriteria(Category.class);
                c2.add(Restrictions.eq("cat_id", categoryId));
                Category category = (Category) c2.uniqueResult();

                if (category != null) {

                    c1.add(Restrictions.eq("category", category));

                } else {

                    responseObject.addProperty("message", "Invalid Category");

                }

            }

        }

        //-------------------category sort-----------------
        //----------------Brand sort-----------------------
        if (sortObj.has("brandId")) {

            //get the brand and search with model
            int brandID = sortObj.get("brandId").getAsInt();

            if (brandID > 0) {

                Criteria c3 = s.createCriteria(Brand.class);
                c3.add(Restrictions.eq("brand_id", brandID));
                Brand brand = (Brand) c3.uniqueResult();

                //load the models
                Criteria c4 = s.createCriteria(Model.class);
                c4.add(Restrictions.eq("brand", brand));
                List<Model> modelList = c4.list();                

                if (brand != null) {

                    c1.add(Restrictions.in("model", modelList));

                } else {

                    responseObject.addProperty("message", "Invalid Brand");

                }

            }

        }

        //----------------Brand sort-----------------------
        //----------------Quality sort-----------------------
        if (sortObj.has("qualityId")) {

            //sort by quality
            int qualityId = sortObj.get("qualityId").getAsInt();

            if (qualityId > 0) {

                Criteria c5 = s.createCriteria(Quality.class);
                c5.add(Restrictions.eq("quality_id", qualityId));
                Quality quality = (Quality) c5.uniqueResult();

                if (quality != null) {

                    c1.add(Restrictions.eq("quality", quality));

                } else {

                    responseObject.addProperty("message", "Invalid Quality");

                }

            }

        }

        //----------------Quality sort-----------------------
        //----------------Color sort-----------------------
        if (sortObj.has("colorId")) {

            //sort by color
            int colorId = sortObj.get("colorId").getAsInt();

            if (colorId > 0) {

                Criteria c6 = s.createCriteria(Color.class);
                c6.add(Restrictions.eq("color_id", colorId));

                Color color = (Color) c6.uniqueResult();

                if (color != null) {

                    c1.add(Restrictions.eq("color", color));

                } else {

                    responseObject.addProperty("message", "Invalid Color");

                }

            }

        }

        //----------------Color sort-----------------------
        if (sortObj.has("priceStart") && sortObj.has("priceEnd")) {

            double priceStart = sortObj.get("priceStart").getAsDouble();
            double priceEnd = sortObj.get("priceEnd").getAsDouble();

            c1.add(Restrictions.ge("price", priceStart));
            c1.add(Restrictions.le("price", priceEnd));

        }

        //Status status = (Status) s.get(Status.class, SortProduct.AVAILABLE_ID); // get the available results

        //c1.add(Restrictions.eq("status", status));

        //sort the product
        responseObject.addProperty("allProductCount", c1.list().size());

        if (sortObj.has("firstResult")) {

            int firstResult = sortObj.get("firstResult").getAsInt();

            c1.setFirstResult(firstResult);

            c1.setMaxResults(SortProduct.MAX_RESULT);

        }

        //get the filter result set
        Status status = (Status) s.get(Status.class, SortProduct.AVAILABLE_ID); // get the available results

        c1.add(Restrictions.eq("status", status));
        List<Product> productList = c1.list();

        for (Product product : productList) {

            product.setAdmin(null);

        }

        s.close();
        responseObject.add("productList", gson.toJsonTree(productList));
        responseObject.addProperty("status", true);
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));

    }

}
