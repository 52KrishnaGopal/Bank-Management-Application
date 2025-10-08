package com.bank.Repositry.Impl;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.bank.Repositry.TranscationRepositry;
import com.bank.models.TranscationInfo;

@Repository
public class TranscationRepositryImpl implements TranscationRepositry
{
	
	private Session session;
	private Transaction transaction;
	
	public TranscationRepositryImpl(SessionFactory sessionFactory)
	{
		session=sessionFactory.openSession();
		transaction=session.getTransaction();
	}

	public void saveTranscation(TranscationInfo transcationInfo) 
	{
		transaction.begin();
		session.save(transcationInfo);
		transaction.commit();
	}

	public void saveTranscationWithdrow(TranscationInfo transcationInfo)
	{
		transaction.begin();
		session.persist(transcationInfo);
		transaction.commit();
	}

	public void saveTransferRecord(TranscationInfo transcationInfo)
	{
		transaction.begin();
		session.persist(transcationInfo);
		transaction.commit();
	}
		public List<TranscationInfo> getAllStatement(int accountno)
	    {
		Query<TranscationInfo> query=session.createQuery("from TranscationInfo where (fromaccount=:arg1 and toaccount=:arg1) or (fromaccount=:arg1 and type='Debite') or (toaccount=:arg2 and type='Credite')",TranscationInfo.class);
		query.setParameter("arg1", accountno);
		query.setParameter("arg2", accountno);
		return query.list();
	    }

}	
