package com.bank.Controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class homeController
{
	@GetMapping("")
	public String getHomeView(HttpSession ses)
	{
		if(ses.getAttribute("username")==null)
			return "user/login-form";
		return "home/index";
	}
}
