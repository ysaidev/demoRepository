package com.example.demo.form;

import org.hibernate.validator.constraints.Length;

import com.example.demo.constant.AuthorityKind;
import com.example.demo.constant.UserStatusKind;

import lombok.Data;

/**
 * ユーザー登録画面Formクラス
 *  このクラスには画面の項目を定義
 */
@Data
public class UserListForm {

	
	/** ユーザーID */
	@Length(min=8,max=20)
	private String userId;
	
	/** アカウント状態種別 */
	private UserStatusKind userStatusKind;
	
	/** ユーザー権限種別 */
	private AuthorityKind authorityKind;
	
	/** ユーザー一覧情報から選択されたユーザーID */
	private String selectedUserId;
	
	/**
	 * ユーザー一覧情報から選択されたユーザーIDをクリア
	 * 
	 * @return ユーザー一覧情報から選択されたユーザーIDクリア後のインスタンス
	 */
	public UserListForm clearSelectedUserId() {
		this.selectedUserId = null;
		return this;
	}
}
