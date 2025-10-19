package com.example.demo.form;

import lombok.Data;

@Data
public class ItemListForm {
	
	/** 商品一覧情報から選択された商品No */
	private String selectedItemNo;
	
	/**
	 * 商品一覧情報から選択された商品Noをクリア
	 * 
	 * @return 商品一覧情報から選択された商品Noクリア後のインスタンス
	 */
	public ItemListForm clearSelectedItemNo() {
		this.selectedItemNo = null;
		return this;
	}
	
}
