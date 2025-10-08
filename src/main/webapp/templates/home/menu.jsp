<html>
 <head>
  <link href='/banking-app/resources/CSS/form.css' rel='stylesheet'>
  <link href='/banking-app/resources/CSS/banking.css' rel='stylesheet'>
  <link href='/banking-app/resources/CSS/bootstrap.min.css' rel='stylesheet'>
  <script src='/banking-app/resources/JS/script.js'></script>
 </head>
 <body>
<img src="/banking-app/resources/images/bank.jpg" style='height:28%;width:100%'>
<hr style='border:1px solid red'>
<table style="width:90%;margin:auto">
  <tr>
   <td align='center'><span class='na'>Account holder name:</span>
    	<span style='font-size:1.7vw'>${ sessionScope.username}</span>
   </td>
   <td align='center'><span class='na'>Account number:</span>
      <span id="userAccountNo" style='font-size:1.7vw'>${sessionScope.accountno }</span>
    </td>
  </tr>
</table>
<hr style='border:1px solid red'>
<hr style='border:2px solid blue'>
<table class='tamn' border='1'>
 <tr>
  <td align='center'><a id='home' class='mna' href='/banking-app'>Home</a></td>
  <td align='center'><a id='balance' class='mna' href='/banking-app/services/show-balance'>Show Balance</a></td>
  <td align='center'><a id='deposit' class='mna' href='/banking-app/services/deposite-money'>Deposit Money</a></td>
  <td align='center'><a id='withdraw' class='mna' href='/banking-app/services/withdrow-money'>Withdraw Money</a></td>
  <td align='center'><a id='transfer' class='mna' href='/banking-app/services/transfer-money'>Transfer Money</a></td>
  <td align='center'><a class='mna' href='/banking-app/services/view-statement'>View Statements</a></td>
  <td align='center'><a class='mna' href='/banking-app/logout-success'>Logout</a></td>
 </tr>
</table>
<hr style='border:2px solid blue'>
</body>
</html>