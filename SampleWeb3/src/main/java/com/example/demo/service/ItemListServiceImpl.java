package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.ItemListInfo;
import com.example.demo.entity.ItemInfo;
import com.example.demo.repository.ItemInfoRepository;
import com.github.dozermapper.core.Mapper;

import lombok.RequiredArgsConstructor;

/**
 * 商品一覧画面Service　実装クラス
 * 
 */
@Service
@RequiredArgsConstructor
public class ItemListServiceImpl implements ItemListService{
	
	/* 商品マスタテーブルRepository */
	private final ItemInfoRepository repository;
	
	/* Dozer Mapper */
	private final Mapper mapper;
	
	@Override
	public List<ItemListInfo>editItemList(){
		return toItemListInfos(repository.findAll());
	}

	/**
	 * ユーザー情報EntityのListをユーザー一覧情報DTOのListに変換する
	 * 
	 * @param userInfos ユーザー情報EntityのLisst
	 * @return ユーザー一覧情報DTOのList
	 */
	private List<ItemListInfo> toItemListInfos(List<ItemInfo> itemInfos){
		var itemListInfos = new ArrayList<ItemListInfo>();
		for(ItemInfo itemInfo : itemInfos) {
			var itemListInfo = mapper.map(itemInfo, ItemListInfo.class);
			itemListInfos.add(itemListInfo);
		}
		return itemListInfos;
	}
}
