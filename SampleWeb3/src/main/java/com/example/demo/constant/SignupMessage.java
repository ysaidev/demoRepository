package com.example.demo.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SignupMessage {

	SUCCEED(MessageConst.SIGNUP_RESIST_SUCCEED,false),
	EXISTED_USER_ID(MessageConst.SIGNUP_EXISTED_USER_ID,true);
	
	private String messageID;
	private boolean isError;
	
}
