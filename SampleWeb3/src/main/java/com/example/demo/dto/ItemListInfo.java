package com.example.demo.dto;

import java.time.LocalDateTime;

import lombok.Data;

/**
 * 商品一覧画面DTOクラス
 * 
 */
@Data
public class ItemListInfo {
	
	/** 商品No */
	private String itemNo;
	
	/** 商品名 */	
	private String itemName;

	/** 商品数 */
	private int itemsuryo;
		
	/* 更新日時 */
	private LocalDateTime updateTime;
	
}
