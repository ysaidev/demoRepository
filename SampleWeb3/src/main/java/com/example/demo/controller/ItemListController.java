package com.example.demo.controller;
/**
 * 商品一覧画面Controllerクラス
 * 
 * @author saiwaimasanori
 */

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.constant.SessionKeyConst;
import com.example.demo.constant.URLConst;
import com.example.demo.form.ItemListForm;
import com.example.demo.service.ItemListService;
import com.example.demo.util.AppUtil;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ItemListController {

	/** 商品一覧画面Serviceクラス */
	private final ItemListService service;
	
	/** モデルキー：ユーザー情報リスト */
	private static final String KEY_ITEMLIST = "itemList";
	
	/**	セッションオブジェクト */
	private final HttpSession session;
	
	/**
	 * 画面の初期表示を行う。
	 * 
	 * @param model モデル
	 * @param form フォーム
	 * @return 画面表示
	 */	
	@GetMapping(URLConst.ITEM_LIST)
	public String view(Model model, ItemListForm form) {
		
		model.addAttribute("itemListForm", new ItemListForm());
		//表の作成
		var itemInfos = service.editItemList();
		model.addAttribute(KEY_ITEMLIST,itemInfos);
		return "itemList";
	}
	
	/**
	 * 商品Noを取得し更新画面へ遷移
	 * 
	 * @param model モデル
	 * @param form 入力情報
	 * @return リダイレクトURL
	 */
	@PostMapping(value = URLConst.ITEM_LIST,params = "edit")
	public String updateItem(ItemListForm form) {
		session.setAttribute(SessionKeyConst.SELECTED_ITEM_NO, form.getSelectedItemNo());
		return AppUtil.doRedirect(URLConst.ITEM_EDIT);
	}
	
}
