package com.example.demo.form;

import lombok.Data;

/**
 * ログイン画面 Form
 * 
 * @author saiwaimasanori
 * このクラスには画面の項目を定義
 * 
 */
@Data
public class LoginForm {

	/** ユーザーID */
	private String userId;
	
	/** パスワード */	
	private String password;
}
