package com.example.demo;

public class UseDIClass {
	public static void main(String...args) {
		// UseDIINterfaceMessageクラスのインスタンスを作成。
		UseDIInterfaceMessage message = new UseDIClassMessage();
		// UseDIClassScreenのインスタンス
		UseDIClassScreen screen = new UseDIClassScreen(message); // 依存性注入
		// 表示処理。
		screen.screen();
	}
}