package com.bank.Service;

import com.bank.models.TranscationInfo;

public interface AccountService {
	TranscationInfo UpdateDepositMoney(int amount, int accountno);
	TranscationInfo UpdateWithdrowMoney(int amount, int accountno);
	int getAmount(int accountno);
	TranscationInfo transferAmount(int amount, int faccountno, int accountno);
	

}
