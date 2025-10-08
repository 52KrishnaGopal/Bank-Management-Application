package com.bank.Controller.AccountSevices;


import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import com.bank.Repositry.AccountRepositry;
import com.bank.Service.AccountService;
import com.bank.Service.TranscationService;
import com.bank.models.TranscationInfo;

@Controller
public class depositeMoneyController
{
	@Autowired AccountRepositry accountRepositry;
	@Autowired AccountService accountService;
	@Autowired TranscationService transcationService;
	
	@GetMapping("services/deposite-money")
	public String getDepositeMoneyView()
	{
		return "services/deposit/deposit-money";
	}
	@GetMapping("services/deposit-success")
	public String DepositMoneyInAccount(int amount,HttpSession ses,Model model)
	{
		TranscationInfo transcationInfo=accountService.UpdateDepositMoney(amount,(int)ses.getAttribute("accountno"));
		ses.setAttribute("transcationInfo", transcationInfo);
		return "redirect:deposit-successView";
	}
	@GetMapping("services/deposit-successView")
	public ModelAndView getDepositeMoneySuccessView(HttpSession httpSession)
	{
		ModelAndView modelAndView=new ModelAndView();
		httpSession.getAttribute("transcationInfo");
		modelAndView.setViewName("services/deposit/deposit-money-success");
		return modelAndView;
	}
}
