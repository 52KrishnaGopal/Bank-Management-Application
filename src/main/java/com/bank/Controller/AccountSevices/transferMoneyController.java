package com.bank.Controller.AccountSevices;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.bank.Service.AccountService;
import com.bank.models.TranscationInfo;

@Controller
public class transferMoneyController 
{
	@Autowired private AccountService accountService;
	@GetMapping("services/transfer-money")
	public String getTransferPageView()
	{
		return "services/transfer-money/transfer-form";
	}
	@GetMapping("services/transfer.do")
	public String TransferMoneyToAccount(int amount,int faccountno,HttpSession httpSession,Model model) 
	{
		int dtamount=accountService.getAmount((Integer)httpSession.getAttribute("accountno"));
		if(amount>dtamount)
		{
			model.addAttribute("msg", "Sorrry you do not have sufficient amount for transfer");
			model.addAttribute("amount", amount);
			return "services/transfer-money/transfer-form";
		}
		TranscationInfo transcationInfo=accountService.transferAmount(amount,faccountno,(Integer)httpSession.getAttribute("accountno"));
		model.addAttribute("transcation", transcationInfo);
		return "services/transfer-money/transfer-success";
	}
}
