package com.example.demo.dto;

import lombok.Data;

/**
 * 商品更新情報DTOクラス
 * @author saiwaimasanori
 */
@Data
public class ItemUpdateInfo {

	/** 商品No */
	private String itemNo;
	
	/** 商品名 */	
	private String itemName;
	
	/** 商品数 */
	private Integer itemsuryo;
		
	/** 更新ユーザーID */
	private String updateUserId;
	
}
