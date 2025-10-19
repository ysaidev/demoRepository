package com.example.demo.util;

import java.util.Locale;

import org.springframework.context.MessageSource;

/**
 * アプリケーション共通クラス
 * 
 * @author saiwaimasanori
 */
public class AppUtil {

	/**
	 * メッセージIDから、プロパティファイルに定義されているメッセージを取得
	 * 取得したメッセージ内で置換が必要な場合は引数の置換文字群を使用し置換
	 * 
	 * @param messageSource メッセージソース
	 * @param key メッセージキー
	 * @param params 置換文字群
	 * @return メッセージ
	 */
	public static String getMessage(MessageSource messageSource,String key,Object...params) {
		return messageSource.getMessage(key, params,Locale.JAPAN);
	}
	
	/**
	 * DBのLike検索ように、パラメーターにワイルドカードを付与
	 * 
	 * @param param パラメーター
	 * @return 前後にワイルドカードが追加たパラメーター
	 */
	public static String addWildcard(String param) {
		return "%" + param + "%";
	}
	
	/**
	 * リダイレクト先のURLを受け取り、リダイレクトURLを作成
	 * 
	 * @param url リダイレクト先URL
	 * @return リダイレクトのURL
	 */
	public static String doRedirect(String url) {
		return "redirect:" + url;
	}

}
