package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Table(name="item_mst")
@Data
@AllArgsConstructor
public class ItemInfo {
	/** 商品No */
	@Id
	@Column(name = "item_no")
	private String itemNo;
	
	/** 商品名 */	
	@Column(name = "item_name")
	private String itemName;

	/** 商品数 */
	@Column(name = "item_suryo")
	private int itemsuryo;	
	
	/** 更新日	 */
	@Column(name = "update_time")
	private LocalDateTime updateTime;	
	
	/* デフォルトコンストラクタ */
	public ItemInfo() {
	}
}
