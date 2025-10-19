package com.example.demo.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 商品更新結果メッセージEnumクラス
 * 
 */
@Getter
@AllArgsConstructor
public enum ItemEditMessage {

	SUCCEED(MessageConst.ITEMEDIT_UPDATE_SUCCEED),
	
	FAILED(MessageConst.ITEMEDIT_UPDATE_FAILED);
	
	private String messageId;
	
}
