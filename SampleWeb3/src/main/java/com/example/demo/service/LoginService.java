package com.example.demo.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.UserInfo;
import com.example.demo.repository.UserInfoRepository;

import lombok.RequiredArgsConstructor;

/**
 *ログイン画面　サービス
 *
 * @author saiwaimasanori
 */
@Service
@RequiredArgsConstructor
public class LoginService {

	/** ユーザーマスタテーブルレポジトリー */
	private final UserInfoRepository repository;
	
	/**
	 * ユーザーマスタテーブル　プライマリキー検索
	 * @param userId　ユーザーID
	 * @return　ユーザーマスタテーブルをキー検索した結果
	 */
	public Optional<UserInfo> searchUserById(String userId){
		return repository.findById(userId);
	}
}
