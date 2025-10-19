package com.example.demo.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.demo.constant.URLConst;

import lombok.RequiredArgsConstructor;

/**
 * Spring Securityのカスタマイズ
 * 
 * @author saiwaimasanori
 * 
 */
@EnableWebSecurity
@Configuration
@RequiredArgsConstructor
public class WebSecurityConfig {

	/**	パスワードエンコーダー */
	private final PasswordEncoder passwordEncoder;
	
	/**	ユーザー情報取得Service */
	private final UserDetailsService userDetailsService;
	
	/**	メッセージ取得 */
	private final MessageSource messageSource;
	
	/**	ユーザー名のname属性 */
	private final String USERNAME_PARAMETER = "userId";  
	
	/**
	 * Spring Securityカスタマイズ用
	 * 
	 * @param http カスタマイズパラメータ
	 * @return カスタマイズ結果
	 * @throws Exception 予期せぬ例外
	 */
	@Bean
	SecurityFilterChain securityFillterChain(HttpSecurity http)throws Exception{
		
		//アクセス制限
		http.authorizeHttpRequests(authorize -> authorize.requestMatchers(URLConst.NO_AUTHENTICATION).permitAll()
				.anyRequest().authenticated());
		
		http.formLogin(login -> login.loginPage(URLConst.LOGIN) //自作ログイン画面(Controller)を使うための設定
		.usernameParameter(USERNAME_PARAMETER) //ユーザー名パラメータのname属性
		.defaultSuccessUrl(URLConst.MENU)); //ログイン成功後のリダイレクトURL
		return http.build();
	}
	
	/**
	 * provider定義
	 * 
	 * @return Provider情報
	 */
	@Bean
	AuthenticationProvider daoAuthenticationProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setUserDetailsService(userDetailsService);
		provider.setPasswordEncoder(passwordEncoder);
		provider.setMessageSource(messageSource);
		
	return provider;
	}
	
}
