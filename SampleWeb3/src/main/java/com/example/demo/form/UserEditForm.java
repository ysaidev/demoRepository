package com.example.demo.form;

import com.example.demo.constant.AuthorityKind;
import com.example.demo.constant.UserStatusKind;

import lombok.Data;

/**
 * ユーザー登録画面Fromクラス
 * このクラスには画面の項目を定義 * 
 */
@Data
public class UserEditForm {

	/** ログイン失敗状況をリセットするか（リセットする場合はTrue） */
	private boolean resetsLoginFailure;
	
	/** アカウント状態種別 */
	private UserStatusKind userStatusKind;
	
	/** ユーザー権限種別 */
	private AuthorityKind authorityKind;
	

}
