package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.ItemInfo;

/**
 * 商品マスタテーブルレポジトリー
 * 
 * @author saiwaimasanori
 */
//以下の「@Repository」は削除しても問題ないかも
@Repository
public interface ItemInfoRepository extends JpaRepository<ItemInfo,String>{ 
	
}
