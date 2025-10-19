package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.constant.UserDeleteResult;
import com.example.demo.dto.UserListInfo;
import com.example.demo.dto.UserSearchInfo;
import com.example.demo.entity.UserInfo;
import com.example.demo.repository.UserInfoRepository;
import com.example.demo.util.AppUtil;
import com.github.dozermapper.core.Mapper;

import lombok.RequiredArgsConstructor;

/**
 * ユーザー一覧画面Service　実装クラス
 * 
 */
@Service
@RequiredArgsConstructor
public class UserListServiceImpl implements UserListService{

	/* ユーザー情報テーブルDAO */
	private final UserInfoRepository repository;
	
	/* Dozer Mapper */
	private final Mapper mapper;
		
	@Override
	public List<UserListInfo> editUserList(){
		return toUserListInfos(repository.findAll());
	}
	
	@Override
	public List<UserListInfo> editUserListByParam(UserSearchInfo dto){
		return toUserListInfos(findUserInfoByParam(dto));
	}
	
	@Override
	public UserDeleteResult deleteUserInfoById(String userId) {
		var userInfo = repository.findById(userId);
		if(userInfo.isEmpty()) {
			return UserDeleteResult.ERROR;
		}
		repository.deleteById(userId);
		return UserDeleteResult.SUCCEED;
	}
	
	/**
	 * ユーザー情報取得（条件付き）
	 * ユーザー情報を条件検索
	 * 
	 * @param form 入力情報
	 * @return 検索結果
	 */
	private List<UserInfo>findUserInfoByParam(UserSearchInfo dto){
		var userIdParam = AppUtil.addWildcard(dto.getUserId());
		
		if(dto.getUserStatusKind() != null && dto.getAuthorityKind() != null) {
			return repository.findByUserIdLikeAndUserStatusKindAndAuthorityKind(userIdParam,
					dto.getUserStatusKind(),dto.getAuthorityKind());
		}else if(dto.getUserStatusKind() != null) {
			return repository.findByUserIdLikeAndUserStatusKind(userIdParam,dto.getUserStatusKind());
		}else if(dto.getAuthorityKind() != null){
			return repository.findByUserIdLikeAndAuthorityKind(userIdParam,dto.getAuthorityKind());
		}else {
			return repository.findByUserIdLike(userIdParam);
		}
	}
	
	
	/**
	 * ユーザー情報EntityのListをユーザー一覧情報DTOのListに変換する
	 * 
	 * @param userInfos ユーザー情報EntityのList
	 * @return ユーザー一覧情報DTOのList
	 */
	private List<UserListInfo> toUserListInfos(List<UserInfo> userInfos){
		var userListInfos = new ArrayList<UserListInfo>();
		for(UserInfo userInfo : userInfos) {
			var userListInfo = mapper.map(userInfo, UserListInfo.class);
			userListInfo.setStatus(userInfo.getUserStatusKind().getDisplayValue());
			userListInfo.setAuthority(userInfo.getAuthorityKind().getDisplayValue());
			userListInfos.add(userListInfo);
		}
		return userListInfos;
	}
	
}
