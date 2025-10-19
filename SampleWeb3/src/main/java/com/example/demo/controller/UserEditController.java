package com.example.demo.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.constant.AuthorityKind;
import com.example.demo.constant.SessionKeyConst;
import com.example.demo.constant.URLConst;
import com.example.demo.constant.UserEditMessage;
import com.example.demo.constant.UserStatusKind;
import com.example.demo.dto.UserEditInfo;
import com.example.demo.dto.UserUpdateInfo;
import com.example.demo.entity.UserInfo;
import com.example.demo.form.UserEditForm;
import com.example.demo.service.UserEditService;
import com.example.demo.util.AppUtil;
import com.github.dozermapper.core.Mapper;

import lombok.RequiredArgsConstructor;

/**
 * ユーザー情報更新画面Controllerクラス
 * 
 */
@Controller
@RequiredArgsConstructor
public class UserEditController {

	/** ユーザー情報更新画面Serviceクラス */
	private final UserEditService service;
	
	/**	Dozar Mapper */
	private final Mapper mapper;
	
	/**	メッセージソース */
	private final MessageSource messageSource;
	
	/**	セッションオブジェクト */
	private final HttpSession session;
	
	/**
	 * 前画面のユーザーIDに紐づく、ユーザー情報を取得し画面表示
	 * 
	 * @param model モデル
	 * @return 表示画面
	 * @throws Exception
	 */
	@GetMapping(URLConst.USER_EDIT)
	public String view(Model model,UserEditForm form) throws Exception{
		var userId = (String)session.getAttribute(SessionKeyConst.SELECTED_USER_ID);
		var userInfoOpt = service.searchUserInfo(userId);
		if(userInfoOpt.isEmpty()) {
			throw new Exception("ユーザーIDに該当するユーザー情報が見つかりません。"); 
		}
		setupCommonInfo(model,userInfoOpt.get());
		return "userEdit";
	}
	
	/**
	 * 画面の入力情報をもとにユーザー情報を更新
	 * 
	 * @param model モデル
	 * @param form 入力情報
	 * @param user 
	 * @return 表示画面
	 */
	@PostMapping(value = URLConst.USER_EDIT, params = "update")
	public String updateUser(Model model, UserEditForm form) {
		var updateDto = mapper.map(form, UserUpdateInfo.class);
		updateDto.setUserId((String) session.getAttribute(SessionKeyConst.SELECTED_USER_ID));
		
		var updateResult = service.updateUserInfo(updateDto);
		setupCommonInfo(model, updateResult.getUpdateUserInfo());

		var updateMessage = updateResult.getUpdateMessage();
		model.addAttribute("isError", updateMessage == UserEditMessage.FAILED);
		model.addAttribute("message", AppUtil.getMessage(messageSource, updateMessage.getMessageId()));

		return "userEdit";
	}
	
	/**
	 * 画面表示に必要な共通項目の設定
	 * 
	 * @param model モデル
	 * @param userInfo 入力済みのフォーム情報
	 */
	private void setupCommonInfo(Model model, UserInfo userInfo) {
		
		//画面の入力項目を設定
		model.addAttribute("userEditForm",mapper.map(userInfo, UserEditForm.class));
		
		//画面の表示項目を設定
		model.addAttribute("userEditInfo",mapper.map(userInfo, UserEditInfo.class));
		
		//アカウント状態のセレクトボックスの中身の設定
		model.addAttribute("userStatusKindOptions",UserStatusKind.values());
		
		//所有権限のセレクトボックスの中身の設定
		model.addAttribute("authorityKindOptions",AuthorityKind.values());
		
	}
	
}
