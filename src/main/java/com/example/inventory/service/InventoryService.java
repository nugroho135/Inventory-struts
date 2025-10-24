package com.example.inventory.service;
import com.example.inventory.dao.ItemDao;
import com.example.inventory.dao.InventoryDao;
import com.example.inventory.dao.OrderDao;
import com.example.inventory.model.Item;
import java.util.*;
public class InventoryService {
    private ItemDao itemDao = new ItemDao();
    private InventoryDao inventoryDao = new InventoryDao();
    private OrderDao orderDao = new OrderDao();

    public List<Item> findAllItemsWithStock() throws Exception {
        List<Item> items = itemDao.findAll();
        for(Item it: items) {
            int inv = inventoryDao.totalInventoryForItem(it.getId());
            int ord = orderDao.totalOrderedForItem(it.getId());
            it.setStock(inv - ord);
        }
        return items;
    }
    public List<Item> simpleItems() throws Exception { return itemDao.findAll(); }
    public void saveItem(Item it) throws Exception { itemDao.save(it); }
    public void deleteItem(int id) throws Exception { itemDao.delete(id); }

    public List<com.example.inventory.model.Inventory> listInventories() throws Exception { return inventoryDao.findAllWithItemName(); }
    public void addInventory(int itemId,int qty,String type) throws Exception { inventoryDao.save(itemId,qty,type); }

    public List<com.example.inventory.model.OrderModel> listOrders() throws Exception { return orderDao.findAllWithItemName(); }
    public String placeOrder(com.example.inventory.model.OrderModel om) throws Exception {
        int inv = inventoryDao.totalInventoryForItem(om.getItemId());
        int ord = orderDao.totalOrderedForItem(om.getItemId());
        int remaining = inv - ord;
        if(remaining < om.getQty()) {
            return "Insufficient stock for item id: " + om.getItemId();
        }
        orderDao.save(om);
        return null;
    }
    public List<Map<String,Object>> report() throws Exception {
        List<Map<String,Object>> rows = new ArrayList<>();
        List<Item> items = itemDao.findAll();
        for(Item it: items) {
            int totalInv = inventoryDao.totalInventoryForItem(it.getId());
            int totalOrd = orderDao.totalOrderedForItem(it.getId());
            int remaining = totalInv - totalOrd;
            double revenue = totalOrd * it.getPrice();
            Map<String,Object> r = new HashMap<>();
            r.put("itemName", it.getName());
            r.put("totalOrders", totalOrd);
            r.put("totalInventory", totalInv);
            r.put("remainingStock", remaining);
            r.put("totalRevenue", revenue);
            rows.add(r);
        }
        return rows;
    }
}
