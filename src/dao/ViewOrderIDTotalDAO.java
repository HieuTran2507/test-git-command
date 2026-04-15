package dao;

import config.ConnectionDB;
import entity.Order;
import entity.ViewOrderIDTotal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ViewOrderIDTotalDAO {
    public static List<ViewOrderIDTotal> getAll(int orderID){
        List<ViewOrderIDTotal> view = new ArrayList<>();
        Connection conn = ConnectionDB.openConnection();
        String sql = "SELECT " +
                "oi.order_id, " +
                "SUM(p.price * oi.quantity) as total " +
                "FROM order_item oi " +
                "JOIN product p ON oi.product_id = p.id " +
                "WHERE oi.order_id = ? " +
                "group by oi.order_id;";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,orderID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                ViewOrderIDTotal v = new ViewOrderIDTotal(
                        rs.getInt(1),
                        rs.getDouble(2)
                );
                view.add(v);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }finally {
            ConnectionDB.closeConnection(conn);
        }
        return view;
    }
}
