package com.example.demo.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.constant.ItemEditMessage;
import com.example.demo.constant.SessionKeyConst;
import com.example.demo.constant.URLConst;
import com.example.demo.dto.ItemEditInfo;
import com.example.demo.dto.ItemUpdateInfo;
import com.example.demo.entity.ItemInfo;
import com.example.demo.form.ItemEditForm;
import com.example.demo.service.ItemEditService;
import com.example.demo.util.AppUtil;
import com.github.dozermapper.core.Mapper;

import lombok.RequiredArgsConstructor;

/**
 * 商品数更新画面Controllerクラス
 * 
 */
@Controller
@RequiredArgsConstructor
public class ItemEditController {

	/** 商品数更新画面Serviceクラス */
	private final ItemEditService service;
	
	/**	Dozar Mapper */
	private final Mapper mapper;
	
	/**	メッセージソース */
	private final MessageSource messageSource;
	
	/**	セッションオブジェクト */
	private final HttpSession session;


	@GetMapping(URLConst.ITEM_EDIT)
	public String view(Model model,ItemEditForm form) throws Exception{
		var itemNo = (String)session.getAttribute(SessionKeyConst.SELECTED_ITEM_NO);
		var itemInfoOpt = service.searchItemInfo(itemNo);
		if(itemInfoOpt.isEmpty()) {
			throw new Exception("商品Noに該当する商品情報が見つかりません。"); 
		}
		setupCommonInfo(model,itemInfoOpt.get());
		return "itemEdit";
	}
	
	/**
	 * 画面入力情報をもとにユーザー情報を更新
	 * 
	 * @param model モデル
	 * @param form 入力情報
	 * @return 表示画面
	 */
	@PostMapping(value = URLConst.ITEM_EDIT, params = "update")
	//public String updateItem(Model model, @Validated ItemEditForm form, BindingResult bdResult) {
	public String updateItem(Model model, ItemEditForm form) {
		
		var updateDto = mapper.map(form, ItemUpdateInfo.class);
		updateDto.setItemNo((String) session.getAttribute(SessionKeyConst.SELECTED_ITEM_NO));

		var updateResult = service.updateItemInfo(updateDto);
		setupCommonInfo(model, updateResult.getUpdateItemInfo());

		var updateMessage = updateResult.getUpdateMessage();
		model.addAttribute("isError", updateMessage == ItemEditMessage.FAILED);
		model.addAttribute("message", AppUtil.getMessage(messageSource, updateMessage.getMessageId()));

		return "itemEdit";
	}
	
	/**
	 * 画面表示に必要な共通項目の設定
	 * 
	 * @param model モデル
	 * @param userInfo 入力済みのフォーム情報
	 */
	private void setupCommonInfo(Model model, ItemInfo itemInfo) {
		
		//画面の入力項目を設定
		model.addAttribute("itemEditForm",mapper.map(itemInfo, ItemEditForm.class));
		//画面の表示項目を設定
		model.addAttribute("itemEditInfo",mapper.map(itemInfo, ItemEditInfo.class));
	}
}

