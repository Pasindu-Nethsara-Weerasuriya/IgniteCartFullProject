/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import hibernate.Address;
import hibernate.DeliveryType;
import hibernate.HibernateUtil;
import hibernate.OrderItem;
import hibernate.OrderStatus;
import hibernate.Orders;
import hibernate.Product;
import hibernate.Users;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.PayHere;
import model.Util;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author pneth
 */
@WebServlet(name = "Checkout", urlPatterns = {"/Checkout"})
public class Checkout extends HttpServlet {

    private static final int ORDER_PENDING_VALUE = 1;
    private static final int WITHIN_COLOMBO = 1;
    private static final int OUTOF_COLOMBO = 2;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();
        JsonObject responseObject = new JsonObject();

        JsonObject checkout = gson.fromJson(request.getReader(), JsonObject.class);

        responseObject.addProperty("status", false);

        //get the data from checkout
        String productId = checkout.get("productId").getAsString();
        String productQty = checkout.get("productQty").getAsString();
        String totalPrice = checkout.get("totalPrice").getAsString();

        if (!Util.isInteger(productId)) {

            responseObject.addProperty("message", "Invalid Product");

        } else if (!Util.isInteger(productQty)) {

            responseObject.addProperty("message", "Invalid Product Qty");

        } else if (!Util.isDouble(totalPrice)) {

            responseObject.addProperty("message", "Invalid Product Price");

        } else {

            //get the user from session
            Users users = (Users) request.getSession().getAttribute("user");

            if (users == null) {

                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

            } else {

                //get the address details for checkout process
                SessionFactory sf = HibernateUtil.getSessionFactory();
                Session s = sf.openSession();
                Transaction tr = s.beginTransaction();

                //check the user address
                Criteria c1 = s.createCriteria(Address.class);
                c1.add(Restrictions.eq("users", users));

                if (c1.list().isEmpty()) {

                    responseObject.addProperty("message", "Address is not found!, Please update your profile for set address");

                } else {

                    //get the address from table
                    Address address = (Address) c1.list().get(0);

                    //get the products from table
                    Product product = (Product) s.get(Product.class, Integer.parseInt(productId));

                    if (product == null) {

                        responseObject.addProperty("message", "Can't find product");

                    } else {

                        processCheckOut(s, tr, users, address, productQty, product,totalPrice, responseObject);
                    }

                }

                s.close();

            }

        }

        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responseObject));

    }

    private void processCheckOut(Session s, Transaction tr, Users users, Address address, String productQty, Product product, String totalPrice, JsonObject responseObject) {

        try {

            //get the main details
            //get the details of delivery types
            DeliveryType withInColomboType = (DeliveryType) s.get(DeliveryType.class, Checkout.WITHIN_COLOMBO);
            DeliveryType OutOfColomboType = (DeliveryType) s.get(DeliveryType.class, Checkout.OUTOF_COLOMBO);

            //get the order status details
            OrderStatus pendingStatus = (OrderStatus) s.get(OrderStatus.class, Checkout.ORDER_PENDING_VALUE);
            double amount = 0;
            double total = 0;
            String Items = "";

            //-------------save to orders table------------------
            Orders orders = new Orders();
            orders.setAddress(address);
            orders.setDate(new Date());

            if (address.getCity().getCity_name().equals("Colombo")) {
                //if order address city is colombo
                orders.setDeliveryType(withInColomboType);

                //get the product price with delivery type
                amount += Integer.parseInt(productQty) * withInColomboType.getPrice();

            } else {
                //if delivery address city is out of colombo
                orders.setDeliveryType(OutOfColomboType);

                //get the product price with delivery type
                amount += Integer.parseInt(productQty) * OutOfColomboType.getPrice();

            }

            orders.setOrderStatus(pendingStatus);

            //order total price
            total += amount + Double.parseDouble(totalPrice);
            //System.out.println("total is"+total);
            //System.out.println("productPrice"+Double.parseDouble(totalPrice));
            orders.setTotal(total);
            orders.setUsers(users);

            int orderId = (int) s.save(orders);//get the id from order and save

            //-------------order item save to the table-----------
            OrderItem orderItem = new OrderItem();

            orderItem.setOrders(orders);
            orderItem.setOr_item_qty(Integer.parseInt(productQty));
            orderItem.setProduct(product);

            s.save(orderItem);

            product.setQty(product.getQty() - Integer.parseInt(productQty));//deduct purchaising products from product table

            s.update(product);

            tr.commit(); //commit part

            //set witch procut we are selling and how much teh quantity, this is for payhere mercahna portal
            Items += product.getTitle() + " x " + Integer.parseInt(productQty);

            //start payhere payment process
            String merahantID = "1224109";
            String merchantSecret = "MTY4Mjc4ODY0MTMyNDA5OTUwNjk1NTE0NDA0OTMyNTY3NzAzMDcy";
            String orderID = String.valueOf(orderId);
            String currency = "LKR";
            String formattedAmount = new DecimalFormat("0.00").format(total);
            System.out.println("format Amount"+formattedAmount);
            String merchantSecretMD5 = PayHere.generateMD5(merchantSecret);

            //from payhere util class
            String hash = PayHere.generateMD5(merahantID + orderID + formattedAmount + currency + merchantSecretMD5);

            //create json object for payhere
            JsonObject PayhereObject = new JsonObject();

            PayhereObject.addProperty("sandbox", true);
            PayhereObject.addProperty("merchant_id", merahantID);
            PayhereObject.addProperty("return_url", "");
            PayhereObject.addProperty("cancel_url", "");
            PayhereObject.addProperty("notify_url", "https://444757782587.ngrok-free.app -> http://localhost:8080/IgniteCart/VerifyPayment");
            PayhereObject.addProperty("order_id", orderID);
            PayhereObject.addProperty("items", Items);
            PayhereObject.addProperty("amount", formattedAmount);
            PayhereObject.addProperty("currency", currency);
            PayhereObject.addProperty("hash", hash);
            PayhereObject.addProperty("first_name", users.getFname());
            PayhereObject.addProperty("last_name", users.getLname());
            PayhereObject.addProperty("email", users.getEmail());
            PayhereObject.addProperty("phone", users.getMobile());
            PayhereObject.addProperty("address", address.getLine1()+", "+address.getLine2());
            PayhereObject.addProperty("city", address.getCity().getCity_name());
            PayhereObject.addProperty("country", "Sri Lanka");
            
            responseObject.addProperty("status", true); // true the response status
            responseObject.addProperty("message", "Checkout Completed");
            responseObject.add("PayhereObject", new Gson().toJsonTree(PayhereObject));
            
            //"sandbox": true,
            //"merchant_id": "121XXXX",    // Replace your Merchant ID
            //"return_url": undefined,     // Important
            //"cancel_url": undefined,     // Important
            //"notify_url": "http://sample.com/notify",
            //"order_id": "ItemNo12345",
            //"items": "Door bell wireles",
            //"amount": "1000.00",
            //"currency": "LKR",
            //"hash": "45D3CBA93E9F2189BD630ADFE19AA6DC", // *Replace with generated hash retrieved from backend
            //"first_name": "Saman",
            //"last_name": "Perera",
            //"email": "samanp@gmail.com",
            //"phone": "0771234567",
            //"address": "No.1, Galle Road",
            //"city": "Colombo",
            //"country": "Sri Lanka",
            //"delivery_address": "No. 46, Galle road, Kalutara South",
            //"delivery_city": "Kalutara",
            //"delivery_country": "Sri Lanka",
            //"custom_1": "",
            //"custom_2": ""
        } catch (Exception e) {

            //if didn't do anything the operation will be cancle
            tr.rollback();

        }

    }

}
