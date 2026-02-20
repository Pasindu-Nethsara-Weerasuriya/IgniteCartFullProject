/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Admin;
import hibernate.Brand;
import hibernate.Category;
import hibernate.Color;
import hibernate.HibernateUtil;
import hibernate.Model;
import hibernate.Product;
import hibernate.Quality;
import hibernate.Status;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pneth
 */
@MultipartConfig
@WebServlet(name = "AddNewProduct", urlPatterns = {"/AddNewProduct"})
public class AddNewProduct extends HttpServlet {

    private static final int PRODUCT_ACTIVE_STATUS_ID = 1;
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String CategoryId = request.getParameter("catId");
        String BrandId = request.getParameter("brandId");
        String ModelId = request.getParameter("modelId");
        String title = request.getParameter("title");
        String ConditionId = request.getParameter("conditionId");
        String ColorId = request.getParameter("colorId");
        String Qty = request.getParameter("qty");
        String Price = request.getParameter("cost");
        String discount = request.getParameter("discount");
        String Warranty = request.getParameter("warranty");
        String RPolicy = request.getParameter("rPolicy");
        String Description = request.getParameter("description");

        Part part1 = request.getPart("image1");
        Part part2 = request.getPart("image2");
        Part part3 = request.getPart("image3");

        //System.out.println(CategoryId);
        //System.out.println(BrandId);
        //System.out.println(ModelId);
        //System.out.println(title);
        //System.out.println(ConditionId);
        //System.out.println(ColorId);
        //System.out.println(Qty);
        //System.out.println(Price);
        //System.out.println(discount);
        //System.out.println(Warranty);
        //System.out.println(RPolicy);
        //System.out.println(Description);
        //System.out.println("Ok");
        JsonObject responseObject = new JsonObject();
        responseObject.addProperty("status", false);
        SessionFactory sf = HibernateUtil.getSessionFactory();

        Session s = sf.openSession();

        if (request.getSession().getAttribute("admin") == null) {

            responseObject.addProperty("message", "Please signin before add product");

        } else if (!Util.isInteger(CategoryId)) {

            responseObject.addProperty("message", "Invalid Category");

        } else if (Integer.parseInt(CategoryId) == 0) {

            responseObject.addProperty("message", "Please select a Category");

        } else if (!Util.isInteger(BrandId)) {

            responseObject.addProperty("message", "Invalid Brand");

        } else if (Integer.parseInt(BrandId) == 0) {

            responseObject.addProperty("message", "Please select a Brand");

        } else if (!Util.isInteger(ModelId)) {

            responseObject.addProperty("message", "Invalid Model");

        } else if (Integer.parseInt(ModelId) == 0) {

            responseObject.addProperty("message", "Please select a Model");

        } else if (title.isEmpty()) {

            responseObject.addProperty("message", "Please add Title");

        } else if (!Util.isInteger(ConditionId)) {

            responseObject.addProperty("message", "Invalid Product Condition");

        } else if (Integer.parseInt(ConditionId) == 0) {

            responseObject.addProperty("message", "Please choose a Condition");

        } else if (!Util.isInteger(ColorId)) {

            responseObject.addProperty("message", "Invalid Color");

        } else if (Integer.parseInt(ColorId) == 0) {

            responseObject.addProperty("message", "Please select a Color");

        } else if (!Util.isInteger(Qty)) {

            responseObject.addProperty("message", "Please add valid Product Quantity");

        } else if (Integer.parseInt(Qty) <= 0) {

            responseObject.addProperty("message", "Quantity Can't be 0");

        } else if (!Util.isDouble(Price)) {

            responseObject.addProperty("message", "Invalid Price");

        } else if (Double.parseDouble(Price) <= 0) {

            responseObject.addProperty("message", "Product Cost Can't be 0");

        } else if (!Util.isInteger(discount)) {

            responseObject.addProperty("message", "Invalid Discount");

        } else if (discount.isEmpty()) {

            responseObject.addProperty("message", "Please add product discount");

        } else if (!Util.isInteger(Warranty)) {

            responseObject.addProperty("message", "Invalid Warranty");

        } else if (Warranty.isEmpty()) {

            responseObject.addProperty("message", "Please add product Warranty");

        }  else if (!Util.isInteger(RPolicy)) {

            responseObject.addProperty("message", "Invalid Return Policy");

        } else if (RPolicy.isEmpty()) {

            responseObject.addProperty("message", "Please add a product Return Policy");

        } else if (part1.getSubmittedFileName() == null) {

            responseObject.addProperty("message", "Please add a product image 1");

        } else if (part2.getSubmittedFileName() == null) {

            responseObject.addProperty("message", "Please add a product image 2");

        } else if (part3.getSubmittedFileName() == null) {

            responseObject.addProperty("message", "Please add a product image 3");

        } else if (Description.isEmpty()) {

            responseObject.addProperty("message", "Please insert Product Description");

        } else {

            //check the data in the Entity classes
            //check the category
            Category category = (Category) s.get(Category.class, Integer.valueOf(CategoryId));

            if (category == null) {

                responseObject.addProperty("message", "Please select a valid Category");

            } else {

                Brand brand = (Brand) s.get(Brand.class, Integer.valueOf(BrandId));

                if (brand == null) {

                    responseObject.addProperty("message", "Please select a valid brand");

                } else {

                    Model model = (Model) s.get(Model.class, Integer.parseInt(ModelId));

                    if (model == null) {

                        responseObject.addProperty("message", "Please select a valid model");

                    } else {

                        if (model.getBrand().getBrand_id() != brand.getBrand_id()) {

                            responseObject.addProperty("message", "Selected model does not match the selected brand ");

                        } else {

                            Quality quality = (Quality) s.get(Quality.class, Integer.valueOf(ConditionId));

                            if (quality == null) {

                                responseObject.addProperty("message", "Please select a valid Condition");

                            } else {

                                Color color = (Color) s.get(Color.class, Integer.valueOf(ColorId)); //primary key search

                                if (color == null) {

                                    responseObject.addProperty("message", "Please select a valid color");

                                } else {

                                    // if the all is ok then insert the products in to the database
                                    
                                    Product product = new Product();
                                    
                                    product.setModel(model);
                                    product.setTitle(title);
                                    product.setPrice(Double.parseDouble(Price));
                                    product.setQty(Integer.parseInt(Qty));
                                    product.setDescription(Description);
                                    product.setDatetime_added(new Date());
                                    product.setDiscount_precentage(discount);
                                    product.setWarranty(Warranty);
                                    product.setReturn_policy(RPolicy);
                                    product.setCategory(category);
                                    
                                    //chek status in table
                                    Status status = (Status) s.get(Status.class, AddNewProduct.PRODUCT_ACTIVE_STATUS_ID);
                                    
                                    product.setStatus(status);
                                    
                                    product.setQuality(quality);
                                    product.setColor(color);
                                                                        
                                    //get the currently login admin from session
                                    Admin admin = (Admin) request.getSession().getAttribute("admin");
                                    
                                    Criteria c1 = s.createCriteria(Admin.class);
                                    
                                    c1.add(Restrictions.eq("email", admin.getEmail()));
                                    
                                    Admin admin1 = (Admin) c1.uniqueResult();
                                    
                                    product.setAdmin(admin1);
                                    
                                    int id = (int) s.save(product);
                                    s.beginTransaction().commit();
                                    s.close();
                                    
                                    //get the real project path
                                    String projectpath = getServletContext().getRealPath("");
                                    
                                    String newProjectPath = projectpath.replace("build" + File.separator + "web","web" + File.separator + "product-images");
                                    
                                    File productFolder = new File(newProjectPath, String.valueOf(id));
                                    productFolder.mkdir();
                                    
                                    //for image 1
                                    
                                    File file1 = new File(productFolder, "image1.jpg");
                                    Files.copy(part1.getInputStream(), file1.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                    
                                    //for image 2
                                    File file2 = new File(productFolder, "image2.jpg");
                                    Files.copy(part2.getInputStream(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                    
                                    File file3 = new File(productFolder, "image3.jpg");
                                    Files.copy(part3.getInputStream(), file3.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                    
                                    System.out.println(newProjectPath);
                                    
                                    responseObject.addProperty("status", true);
                                    
                                }

                            }

                        }

                    }

                }

            }
        }
        
        Gson gson = new Gson();
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));

        //check the data in the Entity classes
    }

}
