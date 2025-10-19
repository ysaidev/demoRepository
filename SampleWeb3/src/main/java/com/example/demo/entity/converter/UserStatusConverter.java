package com.example.demo.entity.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import com.example.demo.constant.UserStatusKind;

/**
 * ユーザー情報 ユーザー状態種別フィールドConverterクラス
 * 
 */
@Converter
public class UserStatusConverter implements AttributeConverter<UserStatusKind,Boolean> {

	/**
	 * 引数で受け取ったユーザー状態種別Enumを利用可否のbooleanに変換
	 * Entityから取得したデータをDBに格納する型で変換
	 * 
	 * @param ユーザー状態種別Enum
	 * @return 引数で受け取ったユーザー状態種別Enumに保管されているboolean
	 */
	@Override
	public Boolean convertToDatabaseColumn(UserStatusKind userStatus) {
		return userStatus.isDisabled();
	}

	/**
	 * 引数で受け取った権限種別のコード値をユーザー状態種別Enumに変換
	 * DBから取得したデータをEntityの型で変換
	 * 
	 * @param 利用可否
	 * @return 引数で受け取った利用可否からユーザー状態種別Enum
	 */
	@Override
	public UserStatusKind convertToEntityAttribute(Boolean isDisabled) {
		return isDisabled ? UserStatusKind.DISABLED : UserStatusKind.ENABLED;
	}

}
