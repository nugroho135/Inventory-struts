<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<html>
  <head><title>Report</title></head>
  <body>
    <h3>Report</h3>
    <table border="1" cellpadding="5">
      <tr><th>Item</th><th>Total Orders</th><th>Total Inventory</th><th>Remaining Stock</th><th>Total Revenue</th></tr>
      <s:iterator value="reportRows">
        <tr>
          <td><s:property value="itemName"/></td>
          <td><s:property value="totalOrders"/></td>
          <td><s:property value="totalInventory"/></td>
          <td><s:property value="remainingStock"/></td>
          <td><s:property value="totalRevenue"/></td>
        </tr>
      </s:iterator>
    </table>

    <p><a href="index">Back to menu</a></p>
  </body>
</html>
