package a01.Map;

import a01.set.Person;

public class Name {
	String firstname;
	String lastname;

	public Name(String firstname, String lastname) {
		super();
		this.firstname = firstname;
		this.lastname = lastname;
	}

	@Override
	public String toString() {
		return firstname + lastname;
	}

	@Override
	public int hashCode() {

		return (firstname + lastname).hashCode();

	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof Name) {
			Name n = (Name) obj;
			if ((this.firstname.equals(n.firstname)) && (this.lastname.equals(n.lastname)))
				return true;
		}
		return false;

	}

}
