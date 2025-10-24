<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<html>
  <head><title>Orders</title></head>
  <body>
    <h3>Orders</h3>
    <table border="1" cellpadding="5">
      <tr><th>Order No</th><th>Item</th><th>Qty</th></tr>
      <s:iterator value="orders">
        <tr>
          <td><s:property value="orderNo"/></td>
          <td><s:property value="itemName"/></td>
          <td><s:property value="qty"/></td>
        </tr>
      </s:iterator>
    </table>

    <h4>New Order</h4>
    <s:form action="order-save" method="post">
      Order No: <s:textfield name="orderNo"/><br/>
      Item: <s:select name="itemId" list="items" listKey="id" listValue="name"/><br/>
      Qty: <s:textfield name="qty"/><br/>
      <s:submit value="Save"/>
    </s:form>

    <s:if test="message != null">
      <p style="color:red"><s:property value="message"/></p>
    </s:if>

    <p><a href="index">Back to menu</a></p>
  </body>
</html>
