package entity;

public class ViewOrderCustomerProduct {
    private Integer order_id;
    private String customer_name;
    private String product_name;
    private Integer quantity;

    public ViewOrderCustomerProduct() {
    }

    public ViewOrderCustomerProduct(Integer order_id, String customer_name, String product_name, Integer quantity) {
        this.order_id = order_id;
        this.customer_name = customer_name;
        this.product_name = product_name;
        this.quantity = quantity;
    }

    public Integer getOrder_id() {
        return order_id;
    }

    public void setOrder_id(Integer order_id) {
        this.order_id = order_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "ViewOrderCustomerProduct{" +
                "order_id=" + order_id +
                ", customer_name='" + customer_name + '\'' +
                ", product_name='" + product_name + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
