<%@ include file="../csslink.html" %>
<html>
 <body>
 <div class='dvv'>
   <label class='lah' style="color:green;text-decoration:underline;">Deposit Money Success</label>
   <a href="/banking-app" style="font-size:2vw;text-decoration: underline;margin-left:1vw">HOME</a>
  </div>  
 <table style="margin:auto;margin-top:2vw;border-collapse: collapse;font-size:1.8vw;width:45%" border="1" cellpadding="5px">
	 <tr style="background-color:coral;color:white">
		<th colspan="2" style="text-align: center;">Transaction Details</th>
	 </tr>
	 <tr>
		 <th align="left">Transaction id</th>
		 <td>${transcationInfo.tid}</td>
	 </tr>
	 <tr>
		 <th align="left">Name</th>
		 <td>${sessionScope.username}</td>
	 </tr>
	 <tr>
		 <th align="left">Account no</th>
		 <td>${transcationInfo.fromaccount}</td>
	 </tr>
	 <tr>
		 <th align="left">Amount</th>
		 <td style="color:darkgreen">&#8377;${transcationInfo.amount}</td>
	 </tr>
	 <tr>
		 <th align="left">Type</th>
		 <td style="color:darkgreen">Deposit</td>
	 </tr>
	 <tr>
		 <th align="left">Date</th>
		 <td>${transcationInfo.date}</td>
	 </tr>
	 <tr>
		 <th align="left">Time</th>
		 <td>${transcationInfo.time}</td>
	 </tr>
 </table>
 </body>
</html>