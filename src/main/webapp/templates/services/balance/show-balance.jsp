<%@ include file="../../home/menu.jsp" %>
<html>
 <body onload="makeActive('balance')">
 
 <div class='dv'>
  <h2 style='color:green;font-family:cursive'>
  	Hello, <span><%=session.getAttribute("username")%></span> your current balance amount is 
    <span>&#8377;${amount }</span>
  </h2>
 </div>
 </body>
</html>