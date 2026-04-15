package service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;

import config.ConnectionDB;
import config.inputSuggest;
import dao.*;
import entity.*;

public class OrderService {
    // 1. thêm khách hàng
    public void addCustomer(Scanner sc){
        String name = inputSuggest.getString(sc,"nhập tên khách hàng: ");
        Customer c = new Customer(name);
        Boolean chk = CustomerDAO.insert(c);
        if (chk) System.out.println("thêm khách hàng thành công");
        else System.out.println("thêm khách hàng thất bại");
    }

    // 2. thêm sản phẩm
    public void addProduct(Scanner sc){
        String name = inputSuggest.getString(sc,"nhập tên sản phẩm: ");
        Double price = inputSuggest.getDou(sc,"nhập giá sản phẩm: ");
        Product p = new Product(name,price);
        Boolean chk = ProductDAO.addProduct(p);
        if (chk) System.out.println("thêm sản phẩm thành công");
        else System.out.println("thêm sản phẩm không thành công");
    }

    // 3. tạo đơn hàng
    public void createOrder(Scanner sc){
        // nhập id khách hàng
        Integer customer_id = inputSuggest.getInt(sc,"nhập id khách hàng: ");

        Connection conn = ConnectionDB.openConnection();
        try {
            conn.setAutoCommit(false);
            // tạo order
            Integer orderID = OrderDAO.insert(conn, new Order(customer_id));
            if (orderID == -1) throw new SQLException("tạo order thất bại");
            // nhập item
            String flg = "";
            do {
                Integer product_id = inputSuggest.getInt(sc,"nhập id sản phẩm: ");
                Integer quantity = inputSuggest.getInt(sc,"nhập số lượng sản phẩm: ");
                // inser order item
                OrderItem item = new OrderItem(orderID,product_id,quantity);
                Boolean oiChk = OrderItemDAO.insert(conn,item);
                if (!oiChk) throw new SQLException("thêm item thaast bại");
                flg = inputSuggest.getString(sc,"nhập ký tự khác 1 để ngừng: ");
            }while (flg.equals("1"));
            conn.commit();
            System.out.println("tạo đơn hàng thành công");

        } catch (SQLException e) {
            System.out.println("lỗi tạo đơn hàng, rollback");
            if(conn!=null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            ConnectionDB.closeConnection(conn);
        }
    }

    // 4. xem toa bộ đơn hàng
    public void viewAllOrder(){
        List<ViewOrderCustomerProduct> view = new ArrayList<>();
        view = ViewOrderCustomerProductDAO.getall();
        if (view.isEmpty()) System.out.println("danh sách rỗng");
        else {
            Map<Integer, List<ViewOrderCustomerProduct>> map = new LinkedHashMap<>();
            // add dữ liệu vào map
            for(ViewOrderCustomerProduct v : view){
                // kiểm tra order id
                // nếu chưa tồn tại thì tạo map với key là order id và list rỗng để chuẩn bị add dữ liệu
                if (!map.containsKey(v.getOrder_id())) map.put(v.getOrder_id(), new ArrayList<>());
                // lấy value tại order id và add list vào
                map.get(v.getOrder_id()).add(v);
            }

            // in ra
            for(Map.Entry<Integer,List<ViewOrderCustomerProduct>> entry : map.entrySet()){
                List<ViewOrderCustomerProduct> items = entry.getValue();
                // in id và name 1 lần -> get(0)
                System.out.println("order id: "+items.get(0).getOrder_id()+
                        ", customer name: "+items.get(0).getCustomer_name());

                // in các item
                for (ViewOrderCustomerProduct i : items){
                    System.out.println("  product name: "+i.getProduct_name()+
                            "  quantity: "+i.getQuantity());
                }
            }
        }
    }

    // 5. xem total theo order id
    public void viewTotalByOrderID(Scanner sc){
        Integer orderID = inputSuggest.getInt(sc,"nhập order id: ");
        List<ViewOrderIDTotal> view = new ArrayList<>();
        view = ViewOrderIDTotalDAO.getAll(orderID);
        if (view.isEmpty()) System.out.println("danh sách trống");
        else view.forEach(System.out::println);
    }

    // 6. xóa order
    public void deleteOrder(Scanner sc){
        Integer orderID = inputSuggest.getInt(sc,"nhập order id: ");
        Boolean oiDeleteChk = OrderItemDAO.delete(orderID);
        if (!oiDeleteChk) System.out.println("xóa order item thất bại");
        else {
            Boolean oDeleteChk = OrderDAO.delete(orderID);
            if (oDeleteChk) System.out.println("xóa order thành công");
            else System.out.println("xóa order thất bại");
        }
    }
}
