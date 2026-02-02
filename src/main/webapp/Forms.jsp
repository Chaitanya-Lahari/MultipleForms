<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Forms</title>

<style>
body{
    background-color:#f4f6f9;
    font-family: Arial, sans-serif;
}

/* Common fieldset styling */
fieldset{
    width: 400px;
    margin: 30px auto;
    padding: 20px;
    border-radius: 12px;
    border: none;
    box-shadow: 0 4px 10px rgba(0,0,0,0.1);
}

/* Different colors */
.personal{
    background-color:#E3F2FD; /* light blue */
}
.education{
    background-color:#E8F5E9; /* light green */
}
.address{
    background-color:#FFF3E0; /* light orange */
}

legend{
    font-size:18px;
    font-weight:bold;
}

input, select{
    width: 95%;
    padding: 8px;
    margin-top: 6px;
    border-radius: 6px;
    border: 1px solid #ccc;
}

button{
    display:block;
    margin-top: 15px;
    padding: 10px;
    width: 100%;
    border-radius: 8px;
    border: none;
    background-color:#1976D2;
    color:white;
    font-size:16px;
    cursor:pointer;
    width:225px;
    margin: 25px auto;
}

button:hover{
    background-color:#0D47A1;
}
input[type="submit"]{
   display:block;
    margin-top: 15px;
    padding: 10px;
    width: 100%;
    border-radius: 8px;
    border: none;
    background-color:#1976D2;
    color:white;
    font-size:16px;
    cursor:pointer;
    width:225px;
    margin: 25px auto;

}
input[type="submit"]:hover{
   background-color:#0D47A1;
}
</style>

</head>
<body>
<form action="student" method="post">
<fieldset class="personal">
<legend>Personal Details</legend>

<input type="hidden" name="formType" value="personal">

Student Name:
<input type="text" name="name" placeholder="Enter customer name">

Email:
<input type="text" name="email" placeholder="Enter email">

Password:
<input type="password" name="password" placeholder="Enter password">



</fieldset>

<fieldset class="education">
<legend>Education Details</legend>

<input type="hidden" name="formType1" value="education">

Degree:
<input type="text" name="degree">

College:
<input type="text" name="college">



</fieldset>

<fieldset class="address">
<legend>Address Details</legend>

<input type="hidden" name="formType2" value="address">

State:
<select name="state">
<option>Andhra Pradesh</option>
<option>Arunachal Pradesh</option>
<option>Madhya Pradesh</option>
<option>Telangana</option>
<option>Karnataka</option>
</select>

District:
<input type="text" name="district" placeholder="Enter district">

Village:
<input type="text" name="village" placeholder="Enter village">

</fieldset>
<button type="submit">Save</button>
</form>
<form action="view" method="get">
<input type="submit" value="view">
</form>
</body>
</html>
