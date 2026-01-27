<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Register</title>
</head>
<body>
<form action="controller">
  <input type="hidden" name="command" value="add_user"/>
  Name: <input type="text" name="register_userName" value=""/>
  <br/>
  Login: <input type="text" name ="register_login" value=""/>
  <br/>
  Password: <input type="password" name="register_pass" value=""/>
  <br/>
  <input type="submit" name="regUser" value="Register user"/>
  <br/>
  ${register_msg}
</form>
</body>
</html>
