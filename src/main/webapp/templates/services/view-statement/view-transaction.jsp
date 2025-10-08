<%@ include file="../csslink.html" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<div class='dvv'>
   <label class='lah' style="color:pink;text-decoration:underline;">View Statement</label>
   <a href="/banking-app" style="font-size:2vw;text-decoration: underline;margin-left:1vw">HOME</a>
  </div> 
	<table class="table" style='width: 70%; margin: auto;'>
  <caption>List of users</caption>
  <thead style="background-color: black;color: white">
    <tr>
      <th scope="col">tid</th>
      <th scope="col">fromaccount</th>
      <th scope="col">amount</th>
      <th scope="col">date</th>
      <th scope="col">time</th>
      <th scope="col">type</th>
      <th scope="col">toaccount</th>
    </tr>
  </thead>
  <c:forEach var="tra" items="${transcationInfo}">
  <tbody>
    <tr>
      <th scope="row">${tra.tid}</th>
      <td>${tra.fromaccount}</td>
      <td>${tra.amount}</td>
      <td>${tra.date}</td>
      <td>${tra.time}</td>
      <td>${tra.type}</td>
      <td>${tra.toaccount}</td>
    </tr>  
  </tbody>
  </c:forEach>
</table>
</body>
</html>