package com.example.demo;
// クラス宣言 このクラスはUseDIInterfaceMessageを実装している。
// インターフェース内のgetMessage()メソッドを必ず実装する。
public class UseDIClassMessage implements UseDIInterfaceMessage {
	//このクラスはインターフェースのメソッドをオーバーライドしていますという明示。記述ミスの防止。
	@Override
	public String getMessage() {
		return "DIを使うメッセージ";
	}
}
