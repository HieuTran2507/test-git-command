package dao;

import config.ConnectionDB;
import entity.ViewOrderCustomerProduct;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ViewOrderCustomerProductDAO {
    public static List<ViewOrderCustomerProduct> getall(){
        List<ViewOrderCustomerProduct> view = new ArrayList<>();
        Connection conn = ConnectionDB.openConnection();
        String sql = "select o.id as order_id, " +
                "c.name as customer_name, " +
                "p.name as product_name, " +
                "oi.quantity " +
                "from orders o " +
                "inner join customer c on o.customer_id = c.id " +
                "inner join order_item oi on oi.order_id = o.id " +
                "inner join product p on p.id = oi.product_id;";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                ViewOrderCustomerProduct v = new ViewOrderCustomerProduct(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4)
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
