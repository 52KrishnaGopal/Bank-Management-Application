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
		 <td>${transcation.tid}</td>
	 </tr>
	 <tr>
		 <th align="left">Name</th>
		 <td>${sessionScope.username}</td>
	 </tr>
	 <tr>
		 <th align="left">From Account</th>
		 <td>${transcation.fromaccount}</td>
	 </tr>
	 <tr>
		 <th align="left">Amount</th>
		 <td style="color:darkgreen">&#8377;${transcation.amount}</td>
	 </tr>
	 <tr>
		 <th align="left">Type</th>
		 <td style="color:darkgreen">Debit</td>
	 </tr>
	 <tr>
		 <th align="left">Date</th>
		 <td>${transcation.date}</td>
	 </tr>
	 <tr>
		 <th align="left">Time</th>
		 <td>${transcation.time}</td>
	 </tr>
	 <tr>
		 <th align="left">To Account</th>
		 <td>${transcation.toaccount}</td>
	 </tr>
 </table>
 </body>
</html>