package com.example.demo.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.context.MessageSource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.WebAttributes;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.constant.MessageConst;
import com.example.demo.constant.URLConst;
import com.example.demo.form.LoginForm;
import com.example.demo.service.LoginService;
import com.example.demo.util.AppUtil;

import lombok.RequiredArgsConstructor;

/**
 * ログイン画面コントローラー
 * 
 * @author saiwaimasanori
 * 
 */
@Controller
@RequiredArgsConstructor
public class LoginController {
	
	/* ログイン画面 service	 */
	private final LoginService service;
	
	/* PasswordEncoder */
	private final PasswordEncoder passwordEncoder;
	
	/**	メッセージソース */
	private final MessageSource messageSource;
	
	/**	セッション情報 */
	private final HttpSession session;
	
	
	 public static void main(String[] args) {
	        // ここにプログラムの処理を記述します
	        //System.out.println("Hello, Java!");
	}
	
	/**
	 * 初期表示
	 * @param model　モデル
	 * @param form　入力情報
	 * @return　表示画面
	 */
	@GetMapping(URLConst.LOGIN)
	public String view (Model model,LoginForm form) {
		return "login";
	}
	
	/**
	 * ログインエラー画面表示
	 * @param model　モデル
	 * @param form　入力情報
	 * @return　表示画面
	 */
	@GetMapping(value = URLConst.LOGIN,params = "error")
	public String viewWithError(Model model, LoginForm form) {
		var errorInfo = (Exception)session.getAttribute(WebAttributes.AUTHENTICATION_EXCEPTION);
		model.addAttribute("errorMsg",errorInfo.getMessage());	
		return "login";
	}
	
	/**
	 * ログイン処理
	 * @param model　モデル
	 * @param form　入力情報
	 * @return　表示画面
	 */
	@PostMapping(URLConst.LOGIN)
	public String login(Model model,LoginForm form) {
		
		var userInfo = service.searchUserById(form.getUserId());
		//ハッシュ化したデータで比較   左が入力されたパスワード、右がDBに登録されたパスワード
		var isCorrectUserAuth = userInfo.isPresent() 
				&& passwordEncoder.matches(form.getPassword(), userInfo.get().getPassword());
		if(isCorrectUserAuth) {
	 		return "redirect:/menu";
	 	}else {
	 		var errorMsg = AppUtil.getMessage(messageSource, MessageConst.LOGIN_WRONG_INPUT);
	 		model.addAttribute("errorMsg",errorMsg);
	 		return "login";
	 	}
	}
	
}
