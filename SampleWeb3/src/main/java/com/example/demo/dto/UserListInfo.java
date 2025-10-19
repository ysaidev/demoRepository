package com.example.demo.dto;

import java.time.LocalDateTime;

import lombok.Data;
/**
 * ユーザー一覧画面DTOクラス
 * 
 */
@Data
public class UserListInfo {

	/* ユーザーID */
	private String userId;
	
	/* ログイン失敗回数 */
	private int loginFailureCount;
	
	/* アカウントロック日時 */
	private LocalDateTime accountLockedTime;
	
	/* アカウント状態 */
	private String status;
	
	/* ユーザー権限 */
	private String authority;
	
	/* 登録日時 */
	private LocalDateTime createTime;
	
	/* 最終更新日時 */
	private LocalDateTime updateTime;
	
}

