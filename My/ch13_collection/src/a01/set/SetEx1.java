package a01.set;

import java.util.*;

public class SetEx1 {

	public static void main(String[] args) {
		HashSet<String> h = new HashSet<>();

		h.add("A");
		h.add("BA");
		h.add("A"); // 중복제거
		h.add("C");

		System.out.println(h); // 순서랜덤
		System.out.println(h.size()); // 데이터 개수 3개

		// iterator()
		Iterator<String> it = h.iterator();

		while (it.hasNext()) {
			String Al = it.next();
			System.out.println(Al);

		}

		// 향상된 for
		for (String s : h)

			System.out.println(s);
		
		System.out.println("++++++++++++++++++++++++");
		
		// 임의로 만든 클래스 이므로 HashSet 재정의(hashcode(), equals())
		HashSet<Person> h2 = new HashSet<>();
		h2.add(new Person("Park",10));
		h2.add(new Person("Kim",20));
		h2.add(new Person("Kim",20));
		h2.add(new Person("Choi",30));
		
		System.out.println(h2);
		System.out.println(h2.size()); //이게 원래 중복된내용이라 4가나오면안되고 3이나와야함
		
		

	}

}
