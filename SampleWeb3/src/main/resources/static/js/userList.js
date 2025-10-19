/**
 * ユーザー一覧画面
 */
$(function(){
	$('#deleteOkBtn').click(function(){
		$('#deleteBtn').trigger('click');
	});
	
	// テーブルの行をクリックしたときの処理
	$('#userList tbody tr').on('click', function() {
		// すべての行の選択状態を解除
		$('#userList tbody tr').removeClass('table-active');
		// クリックされた行に選択状態のクラスを追加
		$(this).addClass('table-active');
		// 更新ボタン、削除ボタンを活性化
		$('#editBtn').removeAttr('disabled');
		$('#deleteDummyBtn').removeAttr('disabled');
		
		// ユーザーID一時保管
		editSelectedUserId($(this));
	})
});

/**
 * テーブルで選択された行のユーザーIDを画面のhidden要素に保管
 * 
 * @param row 選択された行情報 
 */
function editSelectedUserId(row){
	row.find('td').each(function(){
		var selectedUserId = $(this).attr('id');
		if(selectedUserId.startsWith('userId')){
			$('#selectedUserId').val($(this).text());
			return false;
		}
	});
}
