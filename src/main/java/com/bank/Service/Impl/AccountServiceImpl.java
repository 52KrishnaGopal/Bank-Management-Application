package com.bank.Service.Impl;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.Repositry.AccountRepositry;
import com.bank.Repositry.TranscationRepositry;
import com.bank.Service.AccountService;
import com.bank.Service.TranscationService;
import com.bank.Utility.DateTimeUtility;
import com.bank.models.TranscationInfo;

@Service
public class AccountServiceImpl implements AccountService 
{
	@Autowired AccountRepositry accountRepositry;
	@Autowired DateTimeUtility dateTimeUtility;
	@Autowired TranscationRepositry transcationRepositry;
	@Autowired TranscationService transcationService;

	public TranscationInfo UpdateDepositMoney(int amount, int accountno)
	{
		accountRepositry.UpdateAmount(amount,accountno);
		TranscationInfo transcationInfo=new TranscationInfo();
		transcationInfo.setAmount(amount);
		transcationInfo.setFromaccount(accountno);
		transcationInfo.setTime(dateTimeUtility.getCurrentTime());
		transcationInfo.setDate(dateTimeUtility.getCurrentDate());
		transcationInfo.setType("Credite");
		transcationInfo.setToaccount(accountno);
		transcationRepositry.saveTranscation(transcationInfo);
		return transcationInfo;
	}

	public TranscationInfo UpdateWithdrowMoney(int amount, int accountno)
	{
		accountRepositry.UpdateWithdrowAmount(amount,accountno);
		TranscationInfo transcationInfo=new TranscationInfo();
		transcationInfo.setAmount(amount);
		transcationInfo.setFromaccount(accountno);
		transcationInfo.setTime(dateTimeUtility.getCurrentTime());
		transcationInfo.setDate(dateTimeUtility.getCurrentDate());
		transcationInfo.setType("Debite");
		transcationInfo.setToaccount(accountno);
		transcationRepositry.saveTranscationWithdrow(transcationInfo);
		return transcationInfo;
	}

	public int getAmount(int accountno) 
	{
		return accountRepositry.getAmountByAccountno(accountno);
	}

	public TranscationInfo transferAmount(int amount, int faccountno,int accountno)
	{
	    accountRepositry.transferMoney(amount,faccountno,accountno);
		
	    TranscationInfo transcationInfo=new TranscationInfo();
		transcationInfo.setAmount(amount);
		transcationInfo.setFromaccount(accountno);
		transcationInfo.setTime(dateTimeUtility.getCurrentTime());
		transcationInfo.setDate(dateTimeUtility.getCurrentDate());
		transcationInfo.setType("Debite");
		transcationInfo.setToaccount(faccountno);
		transcationRepositry.saveTransferRecord(transcationInfo);
		return transcationService.saveTransferTransaction(accountno,amount,faccountno);

	}
	


}
