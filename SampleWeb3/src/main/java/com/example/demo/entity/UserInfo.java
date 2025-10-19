package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import com.example.demo.constant.AuthorityKind;
import com.example.demo.constant.UserStatusKind;
import com.example.demo.entity.converter.UserAuthorityConverter;
import com.example.demo.entity.converter.UserStatusConverter;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * ユーザーマスタテーブルEntity
 * @author saiwaimasanori
 */
@Entity
@Table(name="user_mst")
@Data
@AllArgsConstructor
public class UserInfo {

	/* ユーザーID */
	@Id
	@Column(name = "user_id")
	private String userId;
	
	/* パスワード */	
	private String password;
	
	/** ログイン失敗回数	 */
	@Column(name = "login_failure_count")
	private int loginFailureCount = 0;	
	
	/** アカウントロック日時	 */
	@Column(name = "account_locked_time")
	private LocalDateTime accountLockedTime;

	/** ユーザー状態種別(利用可能か(True：利用可能))	 */
	@Column(name = "is_Disabled")
	@Convert(converter = UserStatusConverter.class)
	private UserStatusKind userStatusKind;
	
	/** ユーザー権限種別	 */
	@Column(name = "authority")
	@Convert(converter = UserAuthorityConverter.class)
	private AuthorityKind authorityKind;
	
	/** 登録日時	 */
	@Column(name = "create_time")
	private LocalDateTime createTime;
	
	/** 最終更新日時	 */
	@Column(name = "update_time")
	private LocalDateTime updateTime;	
	
	/* デフォルトコンストラクタ */
	public UserInfo() {
	}

	/**
	 * ログイン失敗回数をインクリメントする
	 * 
	 * @return ログイン失敗回数がインクリメントされたUserInfo
	 */
	public UserInfo incrementLoginFailureCount() {
		return new UserInfo(userId,password,++loginFailureCount,accountLockedTime,userStatusKind,authorityKind,createTime,updateTime);
	}

	/**
	 * ログイン失敗情報をリセットする
	 * 
	 * @return ログイン失敗情報がリセットされたUserInfo
	 */
	public UserInfo resetLoginFailureInfo() {
		return new UserInfo(userId,password,0,null,userStatusKind,authorityKind,createTime,updateTime);
		}

	/**
	 * アカウントロック状態に更新する
	 * 
	 * @return ログイン失敗回数、アカウント
	 */
	public UserInfo updateAccountLocked() {
		return new UserInfo(userId,password,0,LocalDateTime.now(),userStatusKind,authorityKind,createTime,updateTime);
		}
	}

