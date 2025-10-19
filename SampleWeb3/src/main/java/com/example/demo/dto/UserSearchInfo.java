package com.example.demo.dto;

import com.example.demo.constant.AuthorityKind;
import com.example.demo.constant.UserStatusKind;

import lombok.Data;

/**
 * ユーザー一覧画面DTOクラス
 * 
 */
@Data
public class UserSearchInfo {

	/* ユーザーID */
	private String userId;
	
	/* アカウント状態種別 */
	private UserStatusKind userStatusKind;
	
	/* ユーザー権限種別 */
	private AuthorityKind authorityKind;
}
