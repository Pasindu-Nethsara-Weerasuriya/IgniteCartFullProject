package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.HibernateUtil;
import hibernate.Model;
import hibernate.Product;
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
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pneth
 */
@WebServlet(name = "LoadSingleProduct", urlPatterns = {"/LoadSingleProduct"})
public class LoadSingleProduct extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);

        //get product id from request
        String ProductId = request.getParameter("id");

        if (Util.isInteger(ProductId)) {

            SessionFactory sf = HibernateUtil.getSessionFactory();
            Session s = sf.openSession();

            try {

                // primary key search for product table to get products same as product id from request
                Product product = (Product) s.get(Product.class, Integer.valueOf(ProductId));
                System.out.println(product.getTitle());

                if (product.getStatus().getStatus_name().equals("Available")) {

                    product.getAdmin().setAdmin_id(-1);
                    product.getAdmin().setEmail(null);
                    product.getAdmin().setPassword(null);
                    product.getAdmin().setNickname(null);
                    product.getAdmin().setVerification_code(null);

                    //similar product data
                    //get models from model
                    Criteria c2 = s.createCriteria(Model.class);
                    c2.add(Restrictions.eq("brand", product.getModel().getBrand()));
                    List<Model> ModelList = c2.list();

                    //System.out.println("model "+ModelList);
                    //chek the models are in the product class
                    Criteria c3 = s.createCriteria(Product.class);
                    c3.add(Restrictions.in("model", ModelList));

                    //chek if the product id not equal to the product id in here
                    c3.add(Restrictions.ne("id", product.getId()));

                    //set the max show results to 6
                    c3.setMaxResults(6);

                    List<Product> productList = c3.list();

                    for (Product products : productList) {

                        products.getAdmin().setAdmin_id(-1);
                        products.getAdmin().setEmail(null);
                        products.getAdmin().setEmail(null);
                        products.getAdmin().setNickname(null);
                        products.getAdmin().setVerification_code(null);

                    }

                    //similar product data
                    responseObject.add("productList", gson.toJsonTree(productList));//similar products
                    responseObject.add("product", gson.toJsonTree(product));
                    responseObject.addProperty("status", true);

                }

            } catch (Exception e) {

                responseObject.addProperty("message", "Product not found!");

            }
            
            s.close();

        } else {

            responseObject.addProperty("message", "Invalid product id!");

        }

        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));

    }

}
