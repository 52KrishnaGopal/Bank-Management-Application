package com.bank.Controller.AccountSevices;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import com.bank.Service.AccountService;
import com.bank.models.TranscationInfo;

@Controller
public class withdrowMoneyController
{
	@Autowired AccountService accountService;
	
	@GetMapping("services/withdrow-money")
	public String getWithdrowPageView()
	{
		return "services/withdraw/withdrow-money";
	}
	@GetMapping("services/withdrow.do")
	public String WithdrowMoney(int amount,HttpSession httpSession)
	{
		TranscationInfo transcationInfo=accountService.UpdateWithdrowMoney(amount,(Integer)httpSession.getAttribute("accountno"));
		httpSession.setAttribute("transcation", transcationInfo);
		return "redirect:withdrow-success";
	}
	@GetMapping("services/withdrow-success")
	public ModelAndView WithdrowSuccess(HttpSession httpSession)
	{
		ModelAndView modelAndView=new ModelAndView("services/withdraw/withdrow-success");
		modelAndView.addObject("transcation", httpSession.getAttribute("transcation"));
		return modelAndView;
	}
}
