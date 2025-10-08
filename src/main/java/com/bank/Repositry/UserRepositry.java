package com.bank.Repositry;

import com.bank.models.User;

public interface UserRepositry {

	void persistUser(User user);

	User getUserId(String userid);


}
