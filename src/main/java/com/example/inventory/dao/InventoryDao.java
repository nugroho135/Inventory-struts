package com.example.inventory.dao;
import com.example.inventory.model.Inventory;
import com.example.inventory.util.DbUtil;
import java.sql.*; import java.util.*;
public class InventoryDao {
    public List<Inventory> findAllWithItemName() throws Exception {
        List<Inventory> list = new ArrayList<>();
        String sql = "select i.id,i.item_id,i.qty,i.type,it.name from Inventory i join Item it on i.item_id=it.id order by i.id";
        try(Connection c=DbUtil.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            ResultSet rs=p.executeQuery();
            while(rs.next()){
                Inventory inv=new Inventory();
                inv.setId(rs.getInt(1));
                inv.setItemId(rs.getInt(2));
                inv.setQty(rs.getInt(3));
                inv.setType(rs.getString(4));
                inv.setItemName(rs.getString(5));
                list.add(inv);
            }
        }
        return list;
    }
    public void save(int itemId, int qty, String type) throws Exception {
        try(Connection c=DbUtil.getConnection();
            PreparedStatement p=c.prepareStatement("insert into Inventory(item_id,qty,type) values(?,?,?)")) {
            p.setInt(1,itemId); p.setInt(2,qty); p.setString(3,type); p.executeUpdate();
        }
    }
    public int totalInventoryForItem(int itemId) throws Exception {
        try(Connection c=DbUtil.getConnection();
            PreparedStatement p=c.prepareStatement("select coalesce(sum(case when type='T' then qty when type='W' then -qty else 0 end),0) from Inventory where item_id=?")) {
            p.setInt(1,itemId);
            ResultSet rs=p.executeQuery();
            rs.next(); return rs.getInt(1);
        }
    }
}
