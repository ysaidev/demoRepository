package com.example.demo.authentication;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationFailureBadCredentialsEvent;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.example.demo.repository.UserInfoRepository;

import lombok.RequiredArgsConstructor;

/**
 * ユーザー情報生成
 * 
 * @author saiwaimasanori
 */
@Component
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

	/** ユーザーマスタテーブルレポジトリー */
	private final UserInfoRepository repository;
	
	/*	アカウントロックを行うログイン失敗回数境界値 */
	@Value("${security.locking-border-count}")
	private int lockingBoderCount;
	
	/*	アカウントロックの継続時間 */
	@Value("${security.locking-time}")
	private int lockingTime;
	
	/**
	 * ユーザー情報の生成
	 * 
	 * @param username ログインID
	 * @throws UsernameNotFoundException
	 */
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		//ユーザー情報の検索
		var userInfo = repository.findById(username)
				.orElseThrow(() -> new UsernameNotFoundException(username));
		
		var accountLockedTime = userInfo.getAccountLockedTime();
		var isAccountLocked = accountLockedTime != null
				&& accountLockedTime.plusHours(lockingTime).isAfter(LocalDateTime.now());
		
		//ユーザー情報を生成
		return User.withUsername(userInfo.getUserId())
				.password(userInfo.getPassword())
				.authorities(userInfo.getAuthorityKind().getCode())
				.disabled(userInfo.getUserStatusKind().isDisabled())
				.accountLocked(isAccountLocked)
				.build();
	}

	/**
	 * 認証失敗時にログイン失敗回数を加算、ロック日時を更新
	 * 
	 * @param event イベント情報
	 */
	@EventListener
	public void handle(AuthenticationFailureBadCredentialsEvent event) {
		
		var userId = event.getAuthentication().getName();
		repository.findById(userId).ifPresent(userInfo -> { 
			repository.save(userInfo.incrementLoginFailureCount());
		
		var isReachFailureCount = userInfo.getLoginFailureCount() == lockingBoderCount;
		if(isReachFailureCount) {
			repository.save(userInfo.updateAccountLocked());
		}
		});
	}
	/**
	 * 認証成功時にログイン失敗回数をリセット
	 * 
	 * @param event イベント情報
	 */
	@EventListener
	public void handle(AuthenticationSuccessEvent event) {
	var userId = event.getAuthentication().getName();
	repository.findById(userId).ifPresent(userInfo -> {
		repository.save(userInfo.resetLoginFailureInfo());	
	});
	}
}
