<%@ page import="com.hhj.dao.RegistrationDAO" %>
<%@ page import="java.util.*" %>

<html>
<body>

<%
String username = request.getParameter("username");
String password = request.getParameter("password");
String mobile   = request.getParameter("mobile");
String email    = request.getParameter("email");

RegistrationDAO dao = new RegistrationDAO();
boolean ok = dao.insertFromForm(username,password,mobile,email);
%>

<h3><%= ok ? "Inserted successfully (Password hashed)" : "Insert failed" %></h3>

<hr>

<h3>Database Records</h3>

<table border="1">

<tr>
<th>User</th>
<th>Password Hash</th>
<th>Email</th>
<th>About</th>
</tr>

<%
List<Map<String,String>> rows = dao.selectAll();
for(Map<String,String> r : rows){
%>

<tr>
<td><%= r.get("userid") %></td>
<td><%= r.get("password") %></td>
<td><%= r.get("email") %></td>
<td><%= r.get("about") %></td>
</tr>

<% } %>

</table>

</body>
</html>