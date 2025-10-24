package com.example.inventory.action;
import com.example.inventory.model.Inventory;
import com.example.inventory.model.Item;
import com.example.inventory.service.InventoryService;
import java.util.*;
public class InventoryAction {
    private InventoryService service = new InventoryService();
    private List<Inventory> inventories;
    private List<Item> items;
    private int itemId;
    private int qty;
    private String type;

    public String list() throws Exception {
        inventories = service.listInventories();
        items = service.simpleItems();
        return "success";
    }
    public String save() throws Exception {
        service.addInventory(itemId, qty, type);
        return "success";
    }
    // getters/setters
    public List<Inventory> getInventories(){return inventories;}
    public List<Item> getItems(){return items;}
    public void setItemId(int itemId){this.itemId=itemId;}
    public void setQty(int qty){this.qty=qty;}
    public void setType(String type){this.type=type;}
}
