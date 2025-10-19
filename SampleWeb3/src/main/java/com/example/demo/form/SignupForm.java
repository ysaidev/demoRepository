package com.example.demo.form;

import org.hibernate.validator.constraints.Length;

import lombok.Data;

/**
 * ユーザー登録画面 Form
 *  * このクラスには画面の項目を定義
 *  
 */
@Data
public class SignupForm {

		/** ユーザーID */
		@Length(min=8,max=20)
		private String userId;
		
		/** パスワード */	
		@Length(min=8,max=20)
		private String password;
		
}
