package com.bank.Repositry;

import com.bank.models.Account;

public interface AccountRepositry {
	void persistAccount(Account account);
	int getAccountNoById(String userid);
	int getAmountByAccountno(int accountno);
	void UpdateAmount(int amount, int accountno);
	void UpdateWithdrowAmount(int amount, int accountno);
	void transferMoney(int amount, int faccountno, int accountno);
}
