package com.example.demo;

// メッセージ表示用のクラス
public class UseDIClassScreen {
//	フィールドの宣言　
	private UseDIInterfaceMessage UseDIinterfaceMessage;
	
	// コンストラクタ 依存性の注入(DI)
	public UseDIClassScreen(UseDIInterfaceMessage UseDIinterfaceMessage) {
//		メッセージを自分のフィールドに保存
		this.UseDIinterfaceMessage = UseDIinterfaceMessage;
	}
	
	// 表示処理
	public void screen() {
		String msg = UseDIinterfaceMessage.getMessage();
		System.out.println(msg);
	}
}
