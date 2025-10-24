package com.example.inventory.action;
import com.example.inventory.model.OrderModel;
import com.example.inventory.model.Item;
import com.example.inventory.service.InventoryService;
import java.util.*;
public class OrderAction {
    private InventoryService service = new InventoryService();
    private List<OrderModel> orders;
    private List<Item> items;
    private OrderModel model = new OrderModel();
    private String message;

    public String list() throws Exception {
        orders = service.listOrders();
        items = service.simpleItems();
        return "success";
    }
    public String save() throws Exception {
        message = service.placeOrder(model);
        if(message!=null) return "insufficient";
        return "success";
    }
    // getters/setters
    public List<OrderModel> getOrders(){return orders;}
    public List<Item> getItems(){return items;}
    public OrderModel getModel(){return model;}
    public void setModel(OrderModel m){this.model=m;}
    public String getMessage(){return message;}
}
