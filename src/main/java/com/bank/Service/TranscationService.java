package com.bank.Service;


import com.bank.models.TranscationInfo;
public interface TranscationService 
{
	TranscationInfo saveTransferTransaction(int accountno, int amount, int faccountno);	
}
