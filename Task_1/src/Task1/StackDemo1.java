package Task1;

import java.util.Stack;

public class StackDemo1 {

	public static void main(String[] args) {
		Stack<String>BrowserHistory = new Stack<String>();
		
		BrowserHistory.push("Youtube");
		BrowserHistory.push("VS code");
		BrowserHistory.push("Instagram");
		BrowserHistory.push("Wathsapp");
		System.out.println(BrowserHistory);
		
		System.out.println("The Current  Page is :" + BrowserHistory.peek());

		System.out.println("Last Visited Website is :" + BrowserHistory.pop());
		System.out.println(BrowserHistory);
		
	}

}