package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.ItemListInfo;


/**
 * 商品一覧画面Serviceクラス
 * 
 */
public interface ItemListService {

	/**
	 * 商品情報テーブルを全件検索し、商品一覧画面に必要な情報へ変換し返却
	 * 
	 * @return ユーザー情報テーブルの全登録情報
	 */
	public List<ItemListInfo>editItemList();

}
