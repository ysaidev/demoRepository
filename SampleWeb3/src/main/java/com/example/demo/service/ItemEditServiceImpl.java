package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.constant.ItemEditMessage;
import com.example.demo.dto.ItemEditResult;
import com.example.demo.dto.ItemUpdateInfo;
import com.example.demo.entity.ItemInfo;
import com.example.demo.repository.ItemInfoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemEditServiceImpl implements ItemEditService{

	/** 商品情報テーブルRepository */
	private final ItemInfoRepository repository;
	
	@Override
	public Optional<ItemInfo>searchItemInfo(String itemNo){
		return repository.findById(itemNo);
	}

	@Override
	public ItemEditResult updateItemInfo(ItemUpdateInfo itemUpdateInfo) {
		var itemUpdateResult = new ItemEditResult();
		
		//現在の登録商品情報を取得、なければ終了
		//商品が削除されることはないので、この処理は不要。。。
		var updateInfoOpt = repository.findById(itemUpdateInfo.getItemNo());
		if(updateInfoOpt.isEmpty()) {
			itemUpdateResult.setUpdateMessage(ItemEditMessage.FAILED);
			return itemUpdateResult;
		}
		
		//画面の入力情報をセット
		var updateInfo = updateInfoOpt.get();
		updateInfo.setItemsuryo(itemUpdateInfo.getItemsuryo());
		updateInfo.setUpdateTime(LocalDateTime.now());
	
	try {
		repository.save(updateInfo);
	}catch(Exception e) {
		itemUpdateResult.setUpdateMessage(ItemEditMessage.FAILED);
		return itemUpdateResult;
	}
	
	itemUpdateResult.setUpdateItemInfo(updateInfo);
	itemUpdateResult.setUpdateMessage(ItemEditMessage.SUCCEED);
	return itemUpdateResult;
	}
}
