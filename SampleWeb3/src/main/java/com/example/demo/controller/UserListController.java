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
import com.example.demo.constant.UserDeleteResult;
import com.example.demo.constant.UserStatusKind;
import com.example.demo.dto.UserSearchInfo;
import com.example.demo.form.UserListForm;
import com.example.demo.service.UserListService;
import com.example.demo.util.AppUtil;
import com.github.dozermapper.core.Mapper;

import lombok.RequiredArgsConstructor;

/**
 * ユーザー一覧画面Controllerクラス
 * 		
 */
@Controller
@RequiredArgsConstructor
public class UserListController {
	
	/** ユーザー一覧画面Serviceクラス */
	private final UserListService service;
	
	/**	Dozar Mapper */
	private final Mapper mapper;
	
	/**	メッセージソース */
	private final MessageSource messageSource;
	
	/**	セッションオブジェクト */
	private final HttpSession session;
	
	/** モデルキー：ユーザー情報リスト */
	private static final String KEY_USERLIST = "userList";
	
	/** モデルキー：ユーザー情報リスト(アカウント状態) */
	private static final String KEY_USER_STATUS_KIND_OPTIONS = "userStatusKindOptions";
	
	/** モデルキー：ユーザー情報リスト(所有権限) */
	private static final String KEY_AUTHORITY_KIND_OPTIONS = "authorityKindOptions";

	/**
	 * 画面の初期表示を行う。
	 * 画面選択項目「アカウント状態」、「所有権限」の選択肢を生成して渡す
	 * 
	 * @param model モデル
	 * @param form フォーム
	 * @return 画面表示
	 */
	@GetMapping(URLConst.USER_LIST)
	public String view(Model model, UserListForm form) {
		
		//セッションのデータを削除
		session.removeAttribute(SessionKeyConst.SELECTED_USER_ID);
		
		var userInfos = service.editUserList();
		model.addAttribute(KEY_USERLIST,userInfos);
		
		model.addAttribute(KEY_USER_STATUS_KIND_OPTIONS,UserStatusKind.values());
		model.addAttribute(KEY_AUTHORITY_KIND_OPTIONS,AuthorityKind.values());
		
		return "userList";
	}
	
	/**
	 * 検索条件に合致するユーザー情報を画面に表示
	 * 
	 * @param model モデル
	 * @return 表示画面
	 */
	@PostMapping(value = URLConst.USER_LIST,params = "search")
	public String searchUser(Model model,UserListForm form) {

		var searchDto = mapper.map(form,UserSearchInfo.class);
		var userInfos = service.editUserListByParam(searchDto);			
		model.addAttribute(KEY_USERLIST,userInfos);
		
		model.addAttribute(KEY_USER_STATUS_KIND_OPTIONS,UserStatusKind.values());
		model.addAttribute(KEY_AUTHORITY_KIND_OPTIONS,AuthorityKind.values());
		
		return "userList";
	}
	
	/**
	 * ユーザーIDを取得し更新画面へ遷移
	 * 
	 * @param model モデル
	 * @param form 入力情報
	 * @return リダイレクトURL
	 */
	@PostMapping(value = URLConst.USER_LIST,params = "edit")
	public String updateUser(UserListForm form) {
		
		//セッションにデータを保管
		session.setAttribute(SessionKeyConst.SELECTED_USER_ID, form.getSelectedUserId());
		return AppUtil.doRedirect(URLConst.USER_EDIT);
	}
	
	/**
	 * 選択行のユーザー情報を削除し、画面の再表示
	 * 
	 * @param model モデル
	 * @param form 入力情報
	 * @return 表示画面
	 */
	@PostMapping(value = URLConst.USER_LIST,params = "delete")
	public String deleteUser(Model model, UserListForm form) {
		var executeResult = service.deleteUserInfoById(form.getSelectedUserId());
		model.addAttribute("isError",executeResult == UserDeleteResult.ERROR);
		model.addAttribute("message",AppUtil.getMessage(messageSource, executeResult.getMessageId()));
		
		//削除後、フォーム情報の「選択されたユーザーID」は不要になるためクリア
		return searchUser(model,form.clearSelectedUserId());
	}
	
}

