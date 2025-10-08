package com.bank.Service.Impl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.Repositry.TranscationRepositry;
import com.bank.Service.TranscationService;
import com.bank.Utility.DateTimeUtility;
import com.bank.models.TranscationInfo;

@Service
public class TranscationServiceImpl implements TranscationService
{
	@Autowired TranscationRepositry transcationRepositry;
	@Autowired DateTimeUtility dateTimeUtility;
	public TranscationInfo saveTransferTransaction(int accountno, int amount, int faccountno) 
	{
		TranscationInfo transactionInfo=new TranscationInfo();
		transactionInfo.setFromaccount(accountno);
		transactionInfo.setAmount(amount);
		transactionInfo.setType("Credite");
		transactionInfo.setDate(dateTimeUtility.getCurrentDate());
		transactionInfo.setTime(dateTimeUtility.getCurrentTime());
		transactionInfo.setToaccount(faccountno);
		transcationRepositry.saveTransferRecord(transactionInfo);
		return transactionInfo;
	}




}
