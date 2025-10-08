<%@ include file="../csslink.html" %>
<html>
 <body>
 <div class='dvv'>
   <label class='lah' style="color:red;text-decoration:underline;">Withdrow Money</label>
   <a href="/banking-app" style="font-size:2vw;text-decoration: underline;margin-left:1vw">HOME</a>
  </div> 
 <form action="withdrow.do">
  <table class='ta' style="background-color:red">
    <tr>
     <td class='td'>Enter amount:</td>
     <td class='td'><input type='number' value="" name='amount' class='tb' required></td>
     <td class='td'><button class='bt'>Submit</button></td>
    </tr>
   </table>
   <div class="dvv">
   <h4 style="color:red"></h4>
   </div>
  </form> 
 </body>
</html>