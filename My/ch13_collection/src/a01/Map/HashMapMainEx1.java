package a01.Map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HashMapMainEx1 {

	public static void main(String[] args) {
		HashMap<String, String> h1 = new HashMap<String, String>();
		Map<String, String> h2 = new HashMap<String, String>(); // 다형성의개념

		h1.put("a", "aaa");
		h1.put("b", "bbb");
		h1.put("c", "ccc");
		h1.put("d", "ddd");

		System.out.println(h1);

		// for를 통한 key값 출력
		for (String key : h1.keySet()) {
			System.out.println("Key : " + key);
		}

		// 향상된 for entry(key,value)출력

		for (Map.Entry<String, String> entry : h1.entrySet()) {
			System.out.println("Key : " + entry.getKey() + ", Value :" + entry.getValue());
		}

		// iterator()로 출력
		
		// Key만 출력
		Iterator<String> keyIterator = h1.keySet().iterator();
		while (keyIterator.hasNext()) {
			String key = keyIterator.next();
			System.out.println("Key: " + key);
		}

		// Key와 Value 모두 출력
		Iterator<Map.Entry<String, String>> entryIterator = h1.entrySet().iterator();
		while (entryIterator.hasNext()) {
			Map.Entry<String, String> entry = entryIterator.next();
			System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
		}
	}

}
