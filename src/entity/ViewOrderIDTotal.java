package entity;

public class ViewOrderIDTotal {
    private Integer orderID;
    private Double total;

    public ViewOrderIDTotal() {
    }

    public ViewOrderIDTotal(Integer orderID, Double total) {
        this.orderID = orderID;
        this.total = total;
    }

    public Integer getOrderID() {
        return orderID;
    }

    public void setOrderID(Integer orderID) {
        this.orderID = orderID;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "ViewOrderIDTotal{" +
                "orderID=" + orderID +
                ", total=" + total +
                '}';
    }
}

