<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html>
<head><title>Employees</title></head>
<body>
  <h2>Employee List</h2>
  <p><a href="form">Add New Employee</a></p>
  <table border="1" cellpadding="6">
    <tr><th>ID</th><th>Name</th><th>Email</th><th>Salary</th></tr>
    <c:forEach var="e" items="${employees}">
      <tr>
        <td><c:out value="${e.id}"/></td>
        <td><c:out value="${e.name}"/></td>
        <td><c:out value="${e.email}"/></td>
        <td><c:out value="${e.salary}"/></td>
      </tr>
    </c:forEach>
  </table>
</body>
</html>
