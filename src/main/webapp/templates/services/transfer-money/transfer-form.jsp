<%@ include file="../csslink.html" %>
<html>
 <body>
 <div class='dvv'>
   <label class='lah' style="color:orange;text-decoration:underline;">Transfer Money</label>
   <a href="/banking-app" style="font-size:2vw;text-decoration: underline;margin-left:1vw">HOME</a>
  </div> 
 <form action="transfer.do"> 
  <table class='ta' style="background-color:orange">
    <tr>
     <td class='td'>Enter accountno:</td>
     <td class='td'><input type='number' name='faccountno' class='tb' required></td>
     
    </tr>
    <tr>
    	<td class='td'>Enter amount:</td>
        <td class='td'><input type='number' value="${amount}" name='amount' class='tb' required></td>
    </tr>
    <tr>
         <td colspan="2" class='td' align="right"><button class='bt'>Submit</button></td>
    </tr>
   </table>
   <div class="dvv">
   <h4 style="color: red">${msg}</h4>
   </div>
  </form> 
 </body>
</html>