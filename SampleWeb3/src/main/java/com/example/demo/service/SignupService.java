package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.constant.AuthorityKind;
import com.example.demo.constant.UserStatusKind;
import com.example.demo.entity.UserInfo;
import com.example.demo.form.SignupForm;
import com.example.demo.repository.UserInfoRepository;
import com.github.dozermapper.core.Mapper;

import lombok.RequiredArgsConstructor;

/**
 *ユーザー登録画面　サービス
 *
 * @author saiwaimasanori
 */
@Service
@RequiredArgsConstructor
public class SignupService {

	/** ユーザーマスタテーブルレポジトリー */
	private final UserInfoRepository repository;
	
	/** Dozer Mapper */
	private final Mapper mapper;
	
	/* PasswordEncoder */
	private final PasswordEncoder passwordEncoder;
	
	/**
	 * ユーザーマスタテーブル　新規登録
	 * 画面の入力情報を元にユーザー情報テーブルの新規登録
	 * 
	 * @param form 入力内容
	 * @return　重複チェック後、登録情報 
	 */
	public Optional<UserInfo>resistUserInfo(SignupForm form){
		
		//重複チェック
		var userInfoExistedOpt = repository.findById(form.getUserId());
		if(userInfoExistedOpt.isPresent()) {
			return Optional.empty();
		}
		
		//画面データを格納
		var userInfo = mapper.map(form, UserInfo.class);
		//パスワードをハッシュ化し格納
		var encodedPassword = passwordEncoder.encode(form.getPassword());
		userInfo.setPassword(encodedPassword);
		userInfo.setUserStatusKind(UserStatusKind.ENABLED);		
		userInfo.setAuthorityKind(AuthorityKind.ITEM_WATCHER);
		userInfo.setCreateTime(LocalDateTime.now());
		userInfo.setUpdateTime(LocalDateTime.now());

		return Optional.of(repository.save(userInfo));
	}
	
}
