package ecommerce.pojos;

import java.util.List;

public class CreateOrderPojo {

    private List<OrderRequestPojo> orders;

    public List<OrderRequestPojo> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderRequestPojo> orders) {
        this.orders = orders;
    }
}
