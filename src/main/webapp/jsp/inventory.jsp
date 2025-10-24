<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<html>
  <head><title>Inventory</title></head>
  <body>
    <h3>Inventory</h3>
    <table border="1" cellpadding="5">
      <tr><th>ID</th><th>Item</th><th>Qty</th><th>Type</th></tr>
      <s:iterator value="inventories">
        <tr>
          <td><s:property value="id"/></td>
          <td><s:property value="itemName"/></td>
          <td><s:property value="qty"/></td>
          <td><s:property value="type"/></td>
        </tr>
      </s:iterator>
    </table>

    <h4>Add Inventory</h4>
    <s:form action="inventory-save" method="post">
      Item:
      <s:select name="itemId" list="items" listKey="id" listValue="name"/>
      Qty: <s:textfield name="qty"/><br/>
      Type: <s:select name="type">
        <s:option value="T" label="T (Top Up)"/>
        <s:option value="W" label="W (Withdrawal)"/>
      </s:select><br/>
      <s:submit value="Save"/>
    </s:form>

    <p><a href="index">Back to menu</a></p>
  </body>
</html>
