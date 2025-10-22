package a01.set;

public class Person {
	String name;
	int age;

	public Person(String name, int age) {

		this.name = name;
		this.age = age;
	}

	// toString() 재정의
	@Override
	public String toString() {
		return name + " : " + age;
	}

	@Override
	public int hashCode() {

		return (name + age).hashCode(); // 결과는 숫자
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Person) {
			Person p = (Person) obj;
			if ((this.name.equals(p.name)) && (this.age == p.age))
				return true;
		}
		return false;
	}
}
