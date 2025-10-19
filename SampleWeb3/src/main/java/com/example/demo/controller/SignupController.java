package com.example.demo.controller;

import java.util.Optional;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.constant.MessageConst;
import com.example.demo.constant.SignupMessage;
import com.example.demo.constant.URLConst;
import com.example.demo.entity.UserInfo;
import com.example.demo.form.SignupForm;
import com.example.demo.service.SignupService;
import com.example.demo.util.AppUtil;

import lombok.RequiredArgsConstructor;

/**
 * ユーザー登録画面コントローラー
 * 
 * @author saiwaimasanori
 * 
 */
@Controller
@RequiredArgsConstructor
public class SignupController {
		
		/* ユーザー登録画面 service	 */
		private final SignupService service;
		
		/**	メッセージソース */
		private final MessageSource messageSource;
		
		/**
		 * 初期表示
		 * @param model　モデル
		 * @param form　入力情報
		 * @return　表示画面
		 */
		@GetMapping(URLConst.SIGNUP)
		public String view(Model model,SignupForm form) {
			return "signup";
		}
		
		/**
		 * ユーザー登録
		 * @param model　モデル
		 * @param form　入力情報
		 * @return　表示画面
		 */
		@PostMapping(URLConst.SIGNUP)
		public void signup(Model model,@Validated SignupForm form, BindingResult bdResult) {
			if(bdResult.hasErrors()){
				//var message = AppUtil.getMessage(messageSource,MessageConst.FORM_ERROR);
				//model.addAttribute("message",message);
				//model.addAttribute("isError",true);
				editGuideMessage(model,MessageConst.FORM_ERROR,true);
				return;
			}
			
		 	var userInfoOpt = service.resistUserInfo(form);
		 	var signupMessage = judgeMessageKey(userInfoOpt);
			//var message = AppUtil.getMessage(messageSource,signupMessage.getMessageID());
			//model.addAttribute("message",message);	
			//model.addAttribute("isError",signupMessage.isError());
			editGuideMessage(model,signupMessage.getMessageID(),signupMessage.isError());
		}
		
		/**
		 * 画面に表示するガイドメッセージを設定
		 * 
		 * @param model モデル
		 * @param messageId メッセージID
		 * @param isError エラー有無
		 */
		private void editGuideMessage(Model model,String messageId,boolean isError) {
			var message = AppUtil.getMessage(messageSource,messageId);
			model.addAttribute("message",message);
			model.addAttribute("isError",isError);		
		}
		
		/**
		 * ユーザー情報登録の結果メッセージキーを判断する
		 * @param userInfoOpt ユーザー登録結果(登録済みだった場合はEmpty)
		 * @return メッセージキー
		 */
		private SignupMessage judgeMessageKey(Optional<UserInfo>userInfoOpt) {
			if(userInfoOpt.isEmpty()) {
				return SignupMessage.EXISTED_USER_ID;
			}else {
				return SignupMessage.SUCCEED;
			}
		}
	
}











