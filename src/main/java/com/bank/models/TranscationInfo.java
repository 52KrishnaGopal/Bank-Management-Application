package com.bank.models;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;



@Table(name = "transcation")
@Entity
public class TranscationInfo 
{
	@GeneratedValue(generator = "t_sequence")
	@SequenceGenerator(name = "t_sequence",initialValue = 123456,allocationSize = 1)
	@Id 
	int tid;
	int fromaccount;
	int amount;
	String type;
	String date;
	String time;
	int toaccount;
	public int getTid() {
		return tid;
	}
	public void setTid(int tid) {
		this.tid = tid;
	}
	public int getFromaccount() {
		return fromaccount;
	}
	public void setFromaccount(int fromaccount) {
		this.fromaccount = fromaccount;
	}
	public int getAmount() {
		return amount;
	}
	public void setAmount(int amount) {
		this.amount = amount;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	public int getToaccount() {
		return toaccount;
	}
	public void setToaccount(int toaccount) {
		this.toaccount = toaccount;
	}
	
	
}
