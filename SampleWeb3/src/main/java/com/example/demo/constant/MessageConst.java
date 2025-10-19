package com.example.demo.constant;

/**
 * メッセージID定義クラス
 * @author saiwaimasanori
 */
public class MessageConst {

	/** 共通：入力内容誤り */
	public static final String FORM_ERROR = "common.formerror";
	
	/** ログイン画面：入力内容誤り */
	public static final String LOGIN_WRONG_INPUT = "login.wrongInput";
	
	/** ユーザー登録画面：既に登録されているユーザーID */
	public static final String SIGNUP_EXISTED_USER_ID = "signup.existedUserId";
	
	/** ユーザー登録画面：ユーザー登録完了 */
	public static final String SIGNUP_RESIST_SUCCEED = "signup.resistSucceed";

	/** 商品数更新画面：商品更新失敗 */
	public static final String ITEMEDIT_UPDATE_FAILED = "itemEdit.updateFailed";

	/** 商品数更新画面：商品更新完了 */
	public static final String ITEMEDIT_UPDATE_SUCCEED = "itemEdit.updateSucceed";
	
	/** ユーザー一覧画面：存在しないユーザーID */
	public static final String USERLIST_NON_EXISTED_USER_ID = "userList.nonExistedUserId";
	
	/** ユーザー一覧画面：ユーザー削除完了 */
	public static final String USERLIST_DELETE_SUCCEED = "userList.deleteSucceed";
	
	/** ユーザー情報更新画面：ユーザー更新失敗 */
	public static final String USEREDIT_UPDATE_FAILED = "userEdit.updateFailed";

	/** ユーザー情報更新画面：ユーザー更新完了 */
	public static final String USEREDIT_UPDATE_SUCCEED = "userEdit.updateSucceed";
}
