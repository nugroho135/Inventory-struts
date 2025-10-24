<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<html>
  <head><title>Items</title></head>
  <body>
    <h3>Items (shows remaining stock)</h3>
    <table border="1" cellpadding="5">
      <tr><th>ID</th><th>Name</th><th>Price</th><th>Stock</th><th>Action</th></tr>
      <s:iterator value="items">
        <tr>
          <td><s:property value="id"/></td>
          <td><s:property value="name"/></td>
          <td><s:property value="price"/></td>
          <td><s:property value="stock"/></td>
          <td>
            <form action="item-delete" method="post" style="display:inline">
              <input type="hidden" name="id" value="<s:property value='id'/>"/>
              <input type="submit" value="Delete"/>
            </form>
          </td>
        </tr>
      </s:iterator>
    </table>

    <h4>Add / Edit Item</h4>
    <s:form action="item-save" method="post">
      <s:hidden name="id"/>
      Name: <s:textfield name="name"/><br/>
      Price: <s:textfield name="price"/><br/>
      <s:submit value="Save"/>
    </s:form>

    <p><a href="index">Back to menu</a></p>
  </body>
</html>
