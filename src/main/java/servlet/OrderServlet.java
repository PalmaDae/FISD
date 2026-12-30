package servlet;

//Написать метод сервлета, который обрабатывает заказ с именем товара, количеством

import entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String count = req.getParameter("count");

        Connection connection = null;
        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/books",
                    "postgres",
                    "010909");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        User user = (User) req.getSession().getAttribute("user");

        String sql = "insert into orders set name = ?, count = ? user_id = ?";

        Order order = new Order(name, count, user);
//        orderService.createOrder(order);

        orderService.createOrder(name, count, user);

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, Integer.parseInt(count));
            ps.setInt(3, user.getId();
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

    }
}
