 package com.bank.Controller.AccountSevices;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import com.bank.Service.TranscationService;

@Controller
public class viewStatementController 
{
	@Autowired TranscationService transcationService;
	
//	@GetMapping("services/view-statement")
//	public String getTranscationView(Model model,HttpSession httpSession)
//	{
//		TranscationInfo traInfo=transcationService.getData();
//		int accountno=traInfo.getFromaccount();
//		httpSession.setAttribute("fromaccount", traInfo);
//		return "redirect:View-statement-success";
//	}
//	@GetMapping("services/View-statement-success")
//	public ModelAndView TranscationSuccess(HttpSession httpSession)
//	{
//		ModelAndView modelAndView=new ModelAndView("services/view-statement/view-transaction");
//		List<TranscationInfo> traInfos=transcationService.getAllView((Integer)httpSession.getAttribute("fromaccount"));
//		modelAndView.addObject("transcationInfo", traInfos);
//		return modelAndView;
//	}
}
