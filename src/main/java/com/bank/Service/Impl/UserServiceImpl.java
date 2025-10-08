package com.bank.Service.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.Repositry.AccountRepositry;
import com.bank.Repositry.UserRepositry;
import com.bank.Service.UserService;
import com.bank.models.Account;
import com.bank.models.User;

@Service
public class UserServiceImpl implements UserService
{
	@Autowired private UserRepositry userRepositry;
	@Autowired private AccountRepositry accountRepositry;
	
	public int saveUser(User user) 
	{
		//command to persist user
		userRepositry.persistUser(user);
		//command to persist account
		Account account=new Account();
		account.setUserId(user.getUserId());
		accountRepositry.persistAccount(account);
		return account.getAccountno();
	}

	public User getuserId(String userid)
	{
		return userRepositry.getUserId(userid);
	}

}
