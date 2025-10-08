package com.bank.Controller;


import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.bank.Repositry.AccountRepositry;
import com.bank.Service.UserService;
import com.bank.models.User;

@Controller
public class userController 
{
	@Autowired
	private UserService userService;
	@Autowired private AccountRepositry accountRepositry;
	
	@GetMapping("login")
	public String getLoginView()
	{
		return "user/login-form";
	}
	@GetMapping("registration")
	public String getRegistrationView()
	{
		return "user/registration-form";
	}
	@PostMapping("register-user")
	public String createRegisterUser(User user,Model model)
	{
		int accountno=userService.saveUser(user);
		model.addAttribute("accountno",accountno);
		model.addAttribute("name",user.getName());
		return "user/register-success";
	}
	@PostMapping("authenticate-user")
	public String getAuthenticateUser(String userid,String password,Model model,HttpSession ses)
	{
		User user= userService.getuserId(userid);
		if(user==null)
		{
			model.addAttribute("msg", "userId Does Not Exits");
			model.addAttribute("userid", userid);
			return "user/login-form";
		}		
		if(!user.getPassword().equals(password))
		{
			model.addAttribute("msg", "Wrong Password");
			model.addAttribute("userid", userid);
			return "user/login-form";
		}
		ses.setAttribute("username", user.getName());
		int accountno=accountRepositry.getAccountNoById(userid);
		ses.setAttribute("accountno", accountno);
		return "redirect:/";
	}
	@GetMapping("logout-success")
	public String getLogoutView(HttpSession ses,Model model)
	{
		model.addAttribute("username", ses.getAttribute("username"));
		ses.invalidate();
		return "user/logout-success";
	}
	
}
