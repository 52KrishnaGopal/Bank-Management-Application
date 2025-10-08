package com.bank.Controller.AccountSevices;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.SessionAttribute;

import com.bank.Repositry.AccountRepositry;
import com.bank.Repositry.TranscationRepositry;
import com.bank.models.TranscationInfo;


@Controller
public class showBalanceController 
{
	@Autowired AccountRepositry accountRepositry;
	@Autowired TranscationRepositry transcationRepositry;
	@GetMapping("services/show-balance")
	public String getShowBalanceView(HttpSession ses,Model model)
	{
		int accountno=(int)ses.getAttribute("accountno");
		int amount=accountRepositry.getAmountByAccountno(accountno);
		model.addAttribute("amount", amount);
		return "services/balance/show-balance";
	}
	@GetMapping("services/view-statement")
	public String getTranscationView(@SessionAttribute("accountno")int accountno,Model model)
	{
		List<TranscationInfo> traInfos=transcationRepositry.getAllStatement(accountno);
		model.addAttribute("transcationInfo", traInfos);
		return "services/view-statement/view-transaction";
	}
}
