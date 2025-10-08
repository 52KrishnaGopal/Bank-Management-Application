package com.bank.Repositry.Impl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import com.bank.Repositry.UserRepositry;
import com.bank.models.User;

@Repository
public class UserRepositryImpl implements UserRepositry
{
	private Session session;
	private Transaction transaction;
	
	public UserRepositryImpl(SessionFactory sessionFactory)
	{
		session=sessionFactory.openSession();
		transaction=session.getTransaction();
	}

	public void persistUser(User user) 
	{
		transaction.begin();
		session.persist(user);
		transaction.commit();;
	}

	public User getUserId(String userid)
	{
		User user= session.get(User.class, userid);
		return user;
	}
		

}
