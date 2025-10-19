package com.example.demo.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * ユーザー更新結果メッセージEnumクラス
 * 
 */
@Getter
@AllArgsConstructor
public enum UserEditMessage {

	SUCCEED(MessageConst.USEREDIT_UPDATE_SUCCEED),
	
	FAILED(MessageConst.USEREDIT_UPDATE_FAILED);
	
	private String messageId;
	
}
