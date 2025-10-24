package com.example.inventory.dao;
import com.example.inventory.model.OrderModel;
import com.example.inventory.util.DbUtil;
import java.sql.*; import java.util.*;
public class OrderDao {
    public List<OrderModel> findAllWithItemName() throws Exception {
        List<OrderModel> list=new ArrayList<>();
        String sql = "select o.order_no,o.item_id,o.qty,it.name from Orders o join Item it on o.item_id=it.id order by o.order_no";
        try(Connection c=DbUtil.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            ResultSet rs=p.executeQuery();
            while(rs.next()){
                OrderModel om=new OrderModel();
                om.setOrderNo(rs.getString(1));
                om.setItemId(rs.getInt(2));
                om.setQty(rs.getInt(3));
                om.setItemName(rs.getString(4));
                list.add(om);
            }
        }
        return list;
    }
    public void save(OrderModel om) throws Exception {
        try(Connection c=DbUtil.getConnection();
            PreparedStatement p=c.prepareStatement("insert into Orders(order_no,item_id,qty) values(?,?,?)")) {
            p.setString(1,om.getOrderNo()); p.setInt(2,om.getItemId()); p.setInt(3,om.getQty()); p.executeUpdate();
        }
    }
    public int totalOrderedForItem(int itemId) throws Exception {
        try(Connection c=DbUtil.getConnection();
            PreparedStatement p=c.prepareStatement("select coalesce(sum(qty),0) from Orders where item_id=?")) {
            p.setInt(1,itemId);
            ResultSet rs=p.executeQuery(); rs.next(); return rs.getInt(1);
        }
    }
}
