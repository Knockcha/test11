package a01.Map;

import java.util.*;

public class HashMapEx2 {

	public static void main(String[] args) {
		HashMap<Name,Integer> h1 = new  HashMap<>();
		
		h1.put(new Name("해리","포터1"), 95);
		h1.put(new Name("해리","포터2"), 90);
		h1.put(new Name("해리","포터3"), 85);

		Integer num = h1.get(new Name("해리","포터1"));
		System.out.println("해리포터1 의 성적은? " + num);
		
		System.out.println(h1);
		
	}

}
