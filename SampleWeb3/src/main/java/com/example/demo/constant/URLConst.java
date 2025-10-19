package com.example.demo.constant;
/**
 * URL定数クラス
 * @author saiwaimasanori
 * 
 */
public class URLConst {

	/** ログイン画面 */
	public static final String LOGIN = "/login";
	
	/** ユーザー登録画面 */
	public static final String SIGNUP = "/signup";
	
	/** メニュー画面 */
	public static final String MENU = "/menu";
	
	/** 商品一覧画面 */
	public static final String ITEM_LIST = "/itemList";
	
	/** 商品更新画面 */
	public static final String ITEM_EDIT = "/itemEdit";
	
	/** ユーザー一覧画面 */
	public static final String USER_LIST = "/userList";
	
	/** ユーザー更新画面 */
	public static final String USER_EDIT = "/userEdit";
	
	/** 認証不要画面 */
	public static final String[] NO_AUTHENTICATION = {LOGIN , SIGNUP , "/webjars/**","/css/**"};
}
