/**
 * 商品一覧画面
 */
$(function(){
	$('#deleteOkBtn').click(function(){
		$('#deleteBtn').trigger('click');
	});
	
	// テーブルの行をクリックしたときの処理
	$('#itemList tbody tr').on('click', function() {
		// すべての行の選択状態を解除
		$('#itemList tbody tr').removeClass('table-active');
		// クリックされた行に選択状態のクラスを追加
		$(this).addClass('table-active');
		// 更新ボタン、削除ボタンを活性化
		$('#editBtn').removeAttr('disabled');
		$('#deleteDummyBtn').removeAttr('disabled');
		
		// 商品Noの一時保管
		editSelectedItemNo($(this));
	})
});

/**
 * テーブルで選択された行の商品Noを画面のhidde要素に保管
 * 
 * @param row 選択された行情報 
 */
function editSelectedItemNo(row){
	row.find('td').each(function(){
		var columnId = $(this).attr('id');
		if(columnId.startsWith('itemNo_')){
			$('#selectedItemNo').val($(this).text());
			return false;
		}
	});
}
