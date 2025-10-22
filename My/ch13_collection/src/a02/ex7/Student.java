package a02.ex7;

public class Student {
	public int studentNum;
	public String name;

	public Student(int studentNum, String name) {

		this.studentNum = studentNum;
		this.name = name;
	}

	@Override
	public int hashCode() {
		return studentNum; // 학번기준
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Student) {
			Student student = (Student) obj;
			return studentNum == student.studentNum; // 학번이 같으면 같은 객체
		}
		return false;
	}

}
