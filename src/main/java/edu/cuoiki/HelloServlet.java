package edu.cuoiki;
import com.mysql.cj.jdbc.Driver;
import edu.cuoiki.dao.CategoryDAO;
import edu.cuoiki.dao.NguoiDungDAO;
import edu.cuoiki.dao.ProductDAO;
import edu.cuoiki.dao.orderDAO;
import edu.cuoiki.model.category;
import edu.cuoiki.model.orders;
import edu.cuoiki.model.product;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import edu.cuoiki.model.NguoiDungmodel;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import edu.cuoiki.DatabaseUtil;
@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        if (DatabaseUtil.DB_URL == null) {
            DatabaseUtil.DB_URL = config.getServletContext().getInitParameter("DATABASE_URL");
        }
        if (DatabaseUtil.USER == null) {
            DatabaseUtil.USER = config.getServletContext().getInitParameter("DATABASE_USERNAME");
        }
        if (DatabaseUtil.PASS == null) {
            DatabaseUtil.PASS = config.getServletContext().getInitParameter("DATABASE_PASSWORD");
        }
        System.out.println("DB_URL = " + DatabaseUtil.DB_URL);
        System.out.println("USER   = " + DatabaseUtil.USER);
        System.out.println("PASS   = " + DatabaseUtil.PASS);
        System.out.println("========== UserServlet init");
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        try {
            System.out.println(">>> HelloServlet doGet start <<<");
            NguoiDungDAO nguoidung = new NguoiDungDAO();
            ProductDAO pr=new ProductDAO();
            CategoryDAO cat=new CategoryDAO();
            orderDAO od = new orderDAO();
            int soluong4 = od.soluong(new orders());
            int soluong3 = cat.soluong(new category());
            int soluong2 = pr.soluong(new product());
            int soluong1 =nguoidung.soluong(new NguoiDungmodel());
            request.setAttribute("soluong4", soluong4);
            request.setAttribute("soluong3", soluong3);
            request.setAttribute("soluong1", soluong1);
            request.setAttribute("soluong2", soluong2);
            System.out.println("soluong1 = " + soluong1);
            System.out.println("soluong2 = " + soluong2);
            System.out.println("soluong3 = " + soluong3);
        } catch (Exception e) {
            e.printStackTrace();   }
        request.getRequestDispatcher("/WEB-INF/jsp/home2.jsp").forward(request, response);
    }

    public void destroy() {
    }
}