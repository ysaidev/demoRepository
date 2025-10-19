package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.constant.AuthorityKind;
import com.example.demo.constant.UserStatusKind;
import com.example.demo.entity.UserInfo;

/**
 * ユーザーマスタテーブルレポジトリー
 * 
 * @author saiwaimasanori
 */
@Repository
public interface UserInfoRepository  extends JpaRepository<UserInfo,String>{

	/**
	 * ユーザーIDの部分一致検索
	 * 
	 * @param userId ユーザーID
	 * @return 検索でヒットしたユーザー情報のリスト
	 */
	List<UserInfo>findByUserIdLike(String userId);
	
	/**
	 * ユーザーID、アカウント状態の項目を使用し検索
	 * 
	 * @param userId ユーザーID
	 * @param userStatusKind アカウント状態
	 * @return 検索でヒットしたユーザー情報のリスト
	 */
	List<UserInfo>findByUserIdLikeAndUserStatusKind(String userId,UserStatusKind userStatusKind);
	
	/**
	 * ユーザーID、権限の項目を使用し検索
	 * 
	 * @param userId ユーザーID
	 * @param authtrityKind 権限
	 * @return 検索でヒットしたユーザー情報のリスト
	 */
	List<UserInfo>findByUserIdLikeAndAuthorityKind(String userId, AuthorityKind auhorityKind);
	
	/**
	 * ユーザーID、アカウント状態、権限の項目を使用し検索
	 * 
	 * @param userId ユーザーID
	 * @param userStatusKind userStatusKind アカウント状態
	 * @param authtrityKind 権限
	 * @return 検索でヒットしたユーザー情報のリスト
	 */
	List<UserInfo>findByUserIdLikeAndUserStatusKindAndAuthorityKind(String userId,UserStatusKind userStatusKind,AuthorityKind auhorityKind);

	
}
