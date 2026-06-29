package POJOSerializationDeserialization;

import java.util.List;

public class ECommerceOrders {

    private List<ECommerceOrderDetail> orders;
    public List<ECommerceOrderDetail> getOrders() {
        return orders;
    }
    public void setOrders(List<ECommerceOrderDetail> orders) {
        this.orders = orders;
    }
}
