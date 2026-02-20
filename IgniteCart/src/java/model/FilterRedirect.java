package model;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import javax.persistence.Index;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebFilter(filterName = "FilterRedirect", urlPatterns = {"/signin.html", "/signup.html", "/verifyaccount.html"})

public class FilterRedirect implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession s = req.getSession(false);

        //cash clear
        res.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");

        res.setHeader("Pragma", "no-cache");

        res.setHeader("Expires", "0");
        //cash clear

        if (s != null && s.getAttribute("user") != null) {

            res.sendRedirect("index.html");

        } else {

            chain.doFilter(request, response);

        }

    }

    @Override
    public void destroy() {
    }

}
