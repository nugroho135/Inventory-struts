package com.example.inventory.dao;
import com.example.inventory.model.Item;
import com.example.inventory.util.DbUtil;
import java.sql.*; import java.util.*;
public class ItemDao {
    public List<Item> findAll() throws Exception {
        List<Item> list = new ArrayList<>();
        try(Connection c = DbUtil.getConnection();
            PreparedStatement p = c.prepareStatement("select id,name,price from Item order by id")) {
            ResultSet rs = p.executeQuery();
            while(rs.next()){ list.add(new Item(rs.getInt(1), rs.getString(2), rs.getDouble(3))); }
        }
        return list;
    }
    public void save(Item it) throws Exception {
        if(it.getId()>0) {
            try(Connection c=DbUtil.getConnection();
                PreparedStatement p=c.prepareStatement("update Item set name=?,price=? where id=?")) {
                p.setString(1,it.getName()); p.setDouble(2,it.getPrice()); p.setInt(3,it.getId()); p.executeUpdate();
            }
        } else {
            try(Connection c=DbUtil.getConnection();
                PreparedStatement p=c.prepareStatement("insert into Item(id,name,price) values(?,?,?)")) {
                Statement s=c.createStatement();
                ResultSet rs=s.executeQuery("select coalesce(max(id),0)+1 from Item");
                rs.next();
                int id = rs.getInt(1);
                p.setInt(1,id); p.setString(2,it.getName()); p.setDouble(3,it.getPrice()); p.executeUpdate();
            }
        }
    }
    public void delete(int id) throws Exception {
        try(Connection c = DbUtil.getConnection();
            PreparedStatement p = c.prepareStatement("delete from Item where id=?")) {
            p.setInt(1,id); p.executeUpdate();
        }
    }
    public Item findById(int id) throws Exception {
        try(Connection c=DbUtil.getConnection();
            PreparedStatement p=c.prepareStatement("select id,name,price from Item where id=?")) {
            p.setInt(1,id);
            ResultSet rs=p.executeQuery();
            if(rs.next()) return new Item(rs.getInt(1),rs.getString(2),rs.getDouble(3));
        }
        return null;
    }
}
