package com.example.inventory.action;
import com.example.inventory.model.Item;
import com.example.inventory.service.InventoryService;
import java.util.*;
public class ItemAction {
    private InventoryService service = new InventoryService();
    private List<Item> items;
    private Item model = new Item();
    private int id;

    public String list() throws Exception {
        items = service.findAllItemsWithStock();
        return "success";
    }
    public String save() throws Exception {
        service.saveItem(model);
        return "success";
    }
    public String delete() throws Exception {
        service.deleteItem(id);
        return "success";
    }
    // getters/setters
    public List<Item> getItems(){return items;}
    public Item getModel(){return model;}
    public void setModel(Item m){this.model=m;}
    public void setId(int id){this.id=id;}
}
