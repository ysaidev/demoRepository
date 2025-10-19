package com.example.demo.service;

import java.util.Optional;

import com.example.demo.dto.ItemEditResult;
import com.example.demo.dto.ItemUpdateInfo;
import com.example.demo.entity.ItemInfo;

public interface ItemEditService {

	/**
	 * 商品Noを使って商品情報テーブルを検索し、検索結果を返却します。
	 * 
	 * @param itemNo 商品No
	 * @return 該当の商品情報テーブル登録情報
	 */
	public Optional<ItemInfo>searchItemInfo(String itemNo);
	
	/**
	 * 商品情報テーブルを更新します。
	 * 
	 * @param itemUpdateInfo 商品更新情報
	 * @return 更新結果
	 */
	public ItemEditResult updateItemInfo(ItemUpdateInfo itemUpdateInfo);

}
