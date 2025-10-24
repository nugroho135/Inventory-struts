package com.example.inventory.action;
import com.example.inventory.service.InventoryService;
import java.util.*;
public class ReportAction {
    private InventoryService service = new InventoryService();
    private List<Map<String,Object>> reportRows;
    public String show() throws Exception {
        reportRows = service.report();
        return "success";
    }
    public List<Map<String,Object>> getReportRows(){return reportRows;}
}
