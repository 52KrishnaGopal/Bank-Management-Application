package com.bank.Repositry.Impl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.bank.Repositry.AccountRepositry;
import com.bank.models.Account;

@Repository
public class AccountRepositryImpl implements AccountRepositry
{
	
	private Session session;
	private Transaction transaction;
	
	public AccountRepositryImpl(SessionFactory sessionFactory)
	{
		session=sessionFactory.openSession();
		transaction=session.getTransaction();
	}

	public void persistAccount(Account account) 
	{
		transaction.begin();
		session.persist(account);
		transaction.commit();
	}

	public int getAccountNoById(String userid)
	{
		Query query=session.createQuery("select accountno from Account where userid=:arg");
		query.setParameter("arg", userid);
		int accountno=(int)query.uniqueResult();
		return accountno;
	}

	public int getAmountByAccountno(int accountno) 
	{
		Query query=session.createQuery("select amount from Account where accountno=:arg");
		query.setParameter("arg", accountno);
		int amount=(int)query.uniqueResult();
		return amount;
	}

	public void UpdateAmount(int amount, int accountno)
	{
		Account account=session.get(Account.class, accountno);
		transaction.begin();
		account.setAmount(account.getAmount()+amount);
		transaction.commit();
	}

	public void UpdateWithdrowAmount(int amount, int accountno)
	{
		Account account=session.get(Account.class, accountno);
		transaction.begin();
		account.setAmount(account.getAmount()-amount);
		transaction.commit();
	}

	public void transferMoney(int amount, int faccountno,int accountno)
	{	
		Account toAccount=session.get(Account.class, faccountno);
		Account fromAccount=session.get(Account.class, accountno);
		transaction.begin();
		toAccount.setAmount(toAccount.getAmount()+amount);
		fromAccount.setAmount(fromAccount.getAmount()-amount);
		transaction.commit();
	}


}
