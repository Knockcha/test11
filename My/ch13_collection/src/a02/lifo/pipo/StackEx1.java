package a02.lifo.pipo;

import java.util.Stack;

public class StackEx1 {

	public static void main(String[] args) {
		Stack<String> s = new Stack<>();
		
		s.push("apple1");
		s.push("apple2");
		s.push("apple3");
		
		//1
		System.out.println(s.pop());
		System.out.println(s.pop());
		System.out.println(s.pop());

		//2
		while (!s.isEmpty()) {
			System.out.println(s.pop());
		}

		//3
		Stack<Integer> s2 = new Stack<>();

		s2.push(1);
		s2.push(10);
		s2.push(100);

		System.out.println(s2.pop());
		System.out.println(s2.pop());
		System.out.println(s2.pop());

	}

}
