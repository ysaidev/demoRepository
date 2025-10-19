package com.example.demo.entity.converter;

import jakarta.persistence.AttributeConverter;

import com.example.demo.constant.AuthorityKind;

public class UserAuthorityConverter implements AttributeConverter<AuthorityKind,String> {

	/**
	 * 引数で受け取った権限種別Enumを権限種別のコード値に変換する
	 * Entityから取得したデータをDBに格納する型で変換
	 * 
	 * @param 権限種別Enum
	 * @return 引数で受け取った権限種別Enumに保管されているコード値
	 */
	@Override
	public String convertToDatabaseColumn(AuthorityKind authorityKind) {
		return authorityKind.getCode();
	}
	
	/**
	 * 引数で受け取った権限種別のコード値を権限種別Enumに変換する
	 * DBから取得したデータをEntityの型で変換
	 * 
	 * @param 権限種別のコード値
	 * @return 引数で受け取った権限種別のコード値から逆引きした権限種別Enum
	 */
	@Override
	public AuthorityKind convertToEntityAttribute(String value) {
		return AuthorityKind.from(value);
	}

}
