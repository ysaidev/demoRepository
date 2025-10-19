package com.example.demo.dto;

import com.example.demo.constant.AuthorityKind;
import com.example.demo.constant.UserStatusKind;

import lombok.Data;

/**
 * ユーザー更新情報DTOクラス
 * 
 */
@Data
public class UserUpdateInfo {

	/** ユーザーID */
	private String userId;
	
	/** ログイン失敗状況をリセットするか（リセットする場合はTrue） */
	private boolean resetsLoginFailure;
	
	/** アカウント状態種別 */
	private UserStatusKind userStatusKind;
	
	/** ユーザー権限種別 */
	private AuthorityKind authorityKind;
	

}
