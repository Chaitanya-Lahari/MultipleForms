<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Information</title>

<style>
table {
    background-color:#E3F2FD;
    color:black;
    border-collapse: collapse;
    width: 95%;
    margin: auto;
}
th, td {
    border:1px solid black;
    padding:8px;
    text-align:center;
}
th{
  background-color:orange;
  color:black;
}
</style>
</head>

<body>

<h3 style="color:blue; text-align:center;">Student Information</h3>


<table border="1">
<tr>
  <th>S.No</th>
  <th>ID</th>
  <th>Name</th>
  <th>Email</th>
  <th>Password</th>
  <th>Degree</th>
  <th>College</th>
  <th>State</th>
  <th>District</th>
  <th>Village</th>
</tr>

<c:forEach var="u" items="${users}" varStatus="i">
<tr>
  <td>${i.count}</td>
  <td>${u.student.id}</td>
  <td>${u.student.name}</td>
  <td>${u.student.email}</td>
  <td>${u.student.password}</td>
  <td>${u.education.degree}</td>
  <td>${u.education.college}</td>
  <td>${u.address.state}</td>
  <td>${u.address.district}</td>
  <td>${u.address.village}</td>
</tr>
</c:forEach>

</table>


</body>
</html>
