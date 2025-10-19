package com.example.demo.dto;

import com.example.demo.constant.ItemEditMessage;
import com.example.demo.entity.ItemInfo;

import lombok.Data;

/**
 * 商品編集結果DTOクラス
 * @author saiwaimasanori
 */
@Data
public class ItemEditResult {

	/** 商品更新結果 */
	private ItemInfo updateItemInfo;

	/** 商品更新結果メッセージEnum */
	private ItemEditMessage updateMessage;

}
