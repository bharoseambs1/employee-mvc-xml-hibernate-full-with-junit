<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html>
<head><title>Add Employee</title></head>
<body>
  <h2>Add Employee</h2>
  <form action="save" method="post">
    Name: <input type="text" name="name" required/><br/>
    Email: <input type="email" name="email"/><br/>
    Salary: <input type="number" step="0.01" name="salary"/><br/>
    <button type="submit">Save</button>
  </form>
  <p><a href="list">Back to list</a></p>
</body>
</html>
